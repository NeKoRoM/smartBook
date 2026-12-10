package com.mbridge.msdk.foundation.download.download;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Patterns;
import android.webkit.URLUtil;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.download.DownloadError;
import com.mbridge.msdk.foundation.download.DownloadMessage;
import com.mbridge.msdk.foundation.download.DownloadPriority;
import com.mbridge.msdk.foundation.download.DownloadResourceType;
import com.mbridge.msdk.foundation.download.MBDownloadManager;
import com.mbridge.msdk.foundation.download.OnDownloadStateListener;
import com.mbridge.msdk.foundation.download.resource.MBResourceManager;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.p255b.C16401e;
import com.mbridge.msdk.foundation.same.p255b.EnumC16399c;
import com.mbridge.msdk.foundation.same.p258e.AbstractRunnableC16412a;
import com.mbridge.msdk.foundation.same.report.p270d.C16456c;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.foundation.same.report.p270d.p271a.InterfaceC16454a;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16497an;
import com.mbridge.msdk.foundation.tools.C16499ap;
import com.mbridge.msdk.foundation.tools.C16500aq;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import com.unity3d.services.UnityAdsConstants;
import java.io.IOException;
import java.net.URL;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes12.dex */
public class H5DownLoadManager {
    public static final String SP_ENDING_PAGE_SAVE_TIME = "ending_page_save_time";
    public static final String SP_ENDING_PAGE_SOURCE = "ending_page_source";
    private static final String TAG = "H5DownLoadManager";
    private static volatile H5DownLoadManager sH5Manager;
    private final String DOWN_TYPE = "down_type";
    private final String LOCAL_RID = CampaignEx.JSON_KEY_LOCAL_REQUEST_ID;
    private HTMLResourceManager htmlResourceManager;
    private boolean isUseDownloadModule;
    private CopyOnWriteArrayList<String> mResDownloadingList;
    private ConcurrentMap<String, DownLoadH5SourceListener> mResDownloadingMap;
    private ResourceManager resourceManager;

    public interface H5ResDownloadListerInter {
        void onFailed(String str, String str2);

        void onSuccess(String str, String str2, boolean z2);
    }

    /* JADX INFO: loaded from: classes9.dex */
    public interface IH5SourceDownloadListener extends H5ResDownloadListerInter {
    }

    /* JADX INFO: loaded from: classes3.dex */
    public interface IOnDownLoadH5Source {
        void onFailed(String str);

        void onStart();

        void onSuccess(String str, byte[] bArr, String str2);
    }

    /* JADX INFO: loaded from: classes9.dex */
    public interface ZipDownloadListener extends H5ResDownloadListerInter {
    }

    private H5DownLoadManager() {
        this.isUseDownloadModule = false;
        try {
            this.resourceManager = ResourceManager.getinstance();
            this.htmlResourceManager = HTMLResourceManager.getInstance();
            this.mResDownloadingList = new CopyOnWriteArrayList<>();
            this.mResDownloadingMap = new ConcurrentHashMap();
            C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
            if (c16180gM111490b != null) {
                this.isUseDownloadModule = c16180gM111490b.m111392z(1);
            }
        } catch (Throwable th) {
            C16489af.m112968b(TAG, th.getMessage(), th);
        }
    }

    private void downloadHTML(final C16456c c16456c, final String str, final H5ResDownloadListerInter h5ResDownloadListerInter) {
        try {
            C16489af.m112967b(TAG, "download url:" + str);
            final C16458e c16458e = new C16458e();
            c16458e.m112758a("scenes", "1");
            c16458e.m112758a("url", str);
            if (c16456c != null) {
                c16458e.m112758a("resource_type", Integer.valueOf(c16456c.m112691b()));
            }
            if (this.mResDownloadingList.contains(str)) {
                return;
            }
            this.mResDownloadingList.add(str);
            DownloadTask.getInstance().runTask(new AbstractRunnableC16412a() { // from class: com.mbridge.msdk.foundation.download.download.H5DownLoadManager.2
                @Override // com.mbridge.msdk.foundation.same.p258e.AbstractRunnableC16412a
                public void cancelTask() {
                }

                @Override // com.mbridge.msdk.foundation.same.p258e.AbstractRunnableC16412a
                public void pauseTask(boolean z2) {
                }

                @Override // com.mbridge.msdk.foundation.same.p258e.AbstractRunnableC16412a
                public void runTask() {
                    if (TextUtils.isEmpty(H5DownLoadManager.this.htmlResourceManager.getHtmlContentFromUrl(str))) {
                        DownLoadUtils.getSourceCodeFromNetUrl(str, new IOnDownLoadH5Source() { // from class: com.mbridge.msdk.foundation.download.download.H5DownLoadManager.2.1
                            @Override // com.mbridge.msdk.foundation.download.download.H5DownLoadManager.IOnDownLoadH5Source
                            public void onFailed(String str2) {
                                try {
                                    H5DownLoadManager.this.mResDownloadingList.remove(str);
                                    C163662 c163662 = C163662.this;
                                    H5ResDownloadListerInter h5ResDownloadListerInter2 = h5ResDownloadListerInter;
                                    if (h5ResDownloadListerInter2 != null) {
                                        h5ResDownloadListerInter2.onFailed(str, str2);
                                    }
                                } catch (Exception e3) {
                                    if (MBridgeConstans.DEBUG) {
                                        e3.printStackTrace();
                                    }
                                    C163662 c163663 = C163662.this;
                                    H5ResDownloadListerInter h5ResDownloadListerInter3 = h5ResDownloadListerInter;
                                    if (h5ResDownloadListerInter3 != null) {
                                        h5ResDownloadListerInter3.onFailed(str, str2);
                                    }
                                }
                                C163662 c163664 = C163662.this;
                                if (h5ResDownloadListerInter == null) {
                                    c16458e.m112758a("result", 3);
                                    C163662 c163665 = C163662.this;
                                    c16456c.m112686a("m_download_end", c16458e);
                                    C16457d.m112733a().m112745a("m_download_end", c16456c, (InterfaceC16454a) null);
                                }
                            }

                            @Override // com.mbridge.msdk.foundation.download.download.H5DownLoadManager.IOnDownLoadH5Source
                            public void onStart() {
                            }

                            @Override // com.mbridge.msdk.foundation.download.download.H5DownLoadManager.IOnDownLoadH5Source
                            public void onSuccess(String str2, byte[] bArr, String str3) {
                                try {
                                    H5DownLoadManager.this.mResDownloadingList.remove(str3);
                                    if (bArr == null || bArr.length <= 0) {
                                        return;
                                    }
                                    if (H5DownLoadManager.this.htmlResourceManager.saveResHtmlFile(str3, bArr)) {
                                        C163662 c163662 = C163662.this;
                                        H5ResDownloadListerInter h5ResDownloadListerInter2 = h5ResDownloadListerInter;
                                        if (h5ResDownloadListerInter2 != null) {
                                            h5ResDownloadListerInter2.onSuccess(str3, "", false);
                                            return;
                                        }
                                        c16458e.m112758a("result", 3);
                                        C163662 c163663 = C163662.this;
                                        c16456c.m112686a("m_download_end", c16458e);
                                        C16457d.m112733a().m112745a("m_download_end", c16456c, (InterfaceC16454a) null);
                                        return;
                                    }
                                    C163662 c163664 = C163662.this;
                                    H5ResDownloadListerInter h5ResDownloadListerInter3 = h5ResDownloadListerInter;
                                    if (h5ResDownloadListerInter3 != null) {
                                        h5ResDownloadListerInter3.onFailed(str3, "save file failed");
                                        return;
                                    }
                                    c16458e.m112758a("result", 3);
                                    C163662 c163665 = C163662.this;
                                    c16456c.m112686a("m_download_end", c16458e);
                                    C16457d.m112733a().m112745a("m_download_end", c16456c, (InterfaceC16454a) null);
                                } catch (Exception e3) {
                                    if (MBridgeConstans.DEBUG) {
                                        e3.printStackTrace();
                                    }
                                    C163662 c163666 = C163662.this;
                                    H5ResDownloadListerInter h5ResDownloadListerInter4 = h5ResDownloadListerInter;
                                    if (h5ResDownloadListerInter4 != null) {
                                        h5ResDownloadListerInter4.onFailed(str3, e3.getMessage());
                                        return;
                                    }
                                    c16458e.m112758a("result", 3);
                                    C163662 c163667 = C163662.this;
                                    c16456c.m112686a("m_download_end", c16458e);
                                    C16457d.m112733a().m112745a("m_download_end", c16456c, (InterfaceC16454a) null);
                                }
                            }
                        }, true);
                        c16458e.m112758a("cache", 1);
                        c16456c.m112686a("m_download_start", c16458e);
                        C16457d.m112733a().m112745a("m_download_start", c16456c, (InterfaceC16454a) null);
                        return;
                    }
                    c16458e.m112758a("cache", 2);
                    H5DownLoadManager.this.mResDownloadingList.remove(str);
                    H5ResDownloadListerInter h5ResDownloadListerInter2 = h5ResDownloadListerInter;
                    if (h5ResDownloadListerInter2 != null) {
                        h5ResDownloadListerInter2.onSuccess(str, "", true);
                    }
                    c16456c.m112686a("m_download_start", c16458e);
                    C16457d.m112733a().m112745a("m_download_start", c16456c, (InterfaceC16454a) null);
                }
            });
        } catch (Throwable th) {
            if (MBridgeConstans.DEBUG) {
                th.printStackTrace();
            }
        }
    }

    private void downloadHTMLByDownloadModule(final String str, final H5ResDownloadListerInter h5ResDownloadListerInter) {
        if (TextUtils.isEmpty(str)) {
            if (h5ResDownloadListerInter != null) {
                h5ResDownloadListerInter.onFailed("zip url is null", str);
                return;
            }
            return;
        }
        try {
            new URL(str);
            String str2 = C16401e.m112503a(EnumC16399c.MBRIDGE_700_HTML) + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH;
            String md5 = SameMD5.getMD5(C16500aq.m113099b(str));
            MBDownloadManager.getInstance().download(new DownloadMessage<>(new Object(), str, md5 + ".html", 100, DownloadResourceType.DOWNLOAD_RESOURCE_TYPE_HTML)).withTimeout(ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS).withReadTimeout(30000L).withConnectTimeout(20000L).withDownloadPriority(DownloadPriority.HIGH).withHttpRetryCounter(1).withDirectoryPathInternal(str2).withDownloadStateListener(new OnDownloadStateListener() { // from class: com.mbridge.msdk.foundation.download.download.H5DownLoadManager.1
                @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
                public void onCancelDownload(DownloadMessage downloadMessage) {
                    C16489af.m112964a(H5DownLoadManager.TAG, "下载取消： ");
                    H5ResDownloadListerInter h5ResDownloadListerInter2 = h5ResDownloadListerInter;
                    if (h5ResDownloadListerInter2 != null) {
                        h5ResDownloadListerInter2.onFailed(str, "task cancel");
                    }
                }

                @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
                public void onDownloadComplete(DownloadMessage downloadMessage) {
                    C16489af.m112964a(H5DownLoadManager.TAG, "下载结束： " + downloadMessage.getDownloadUrl() + " " + downloadMessage.getDownloadResourceType() + " " + downloadMessage.getSaveFilePath());
                    H5ResDownloadListerInter h5ResDownloadListerInter2 = h5ResDownloadListerInter;
                    if (h5ResDownloadListerInter2 != null) {
                        h5ResDownloadListerInter2.onSuccess(str, "", false);
                    }
                }

                @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
                public void onDownloadError(DownloadMessage downloadMessage, DownloadError downloadError) {
                    C16489af.m112964a(H5DownLoadManager.TAG, "下载结束失败： " + downloadError.getException().getMessage());
                    H5ResDownloadListerInter h5ResDownloadListerInter2 = h5ResDownloadListerInter;
                    if (h5ResDownloadListerInter2 != null) {
                        h5ResDownloadListerInter2.onFailed(str, downloadError.getException().getMessage());
                    }
                }

                @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
                public void onDownloadStart(DownloadMessage downloadMessage) {
                    C16489af.m112964a(H5DownLoadManager.TAG, "开始下载 html： " + downloadMessage.getDownloadUrl() + " " + downloadMessage.getDownloadResourceType());
                }
            }).build().start();
        } catch (Exception unused) {
            if (h5ResDownloadListerInter != null) {
                h5ResDownloadListerInter.onFailed("zip url is unlawful", str);
            }
        }
    }

    private void downloadZipByDownloadModule(final C16456c c16456c, String str, final ZipDownloadListener zipDownloadListener) {
        if (TextUtils.isEmpty(str)) {
            if (zipDownloadListener != null) {
                zipDownloadListener.onFailed(str, "zip url is null");
                return;
            }
            return;
        }
        try {
            new URL(str);
            final C16458e c16458e = new C16458e();
            c16458e.m112758a("scenes", "1");
            c16458e.m112758a("url", str);
            if (c16456c != null) {
                c16458e.m112758a("resource_type", Integer.valueOf(c16456c.m112691b()));
            }
            String strM112503a = C16401e.m112503a(EnumC16399c.MBRIDGE_700_RES);
            String md5 = SameMD5.getMD5(C16500aq.m113099b(str));
            String str2 = strM112503a + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH;
            final String str3 = strM112503a + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + md5;
            DownloadMessage<?> downloadMessage = new DownloadMessage<>(c16456c, str, md5 + ".zip", 100, DownloadResourceType.DOWNLOAD_RESOURCE_TYPE_ZIP);
            if (c16456c != null) {
                downloadMessage.setUseCronetDownload(c16456c.m112725n());
            }
            MBDownloadManager.getInstance().download(downloadMessage).withReadTimeout(30000L).withConnectTimeout(20000L).withDownloadPriority(DownloadPriority.HIGH).withHttpRetryCounter(1).withDirectoryPathInternal(str2).withTimeout(ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS).withDownloadStateListener(new OnDownloadStateListener() { // from class: com.mbridge.msdk.foundation.download.download.H5DownLoadManager.3
                @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
                public void onCancelDownload(DownloadMessage downloadMessage2) {
                    C16489af.m112964a(H5DownLoadManager.TAG, "下载取消： " + downloadMessage2.getDownloadUrl() + " " + downloadMessage2.getDownloadResourceType());
                    C16458e c16458e2 = c16458e;
                    if (c16458e2 != null) {
                        c16458e2.m112758a("cache", Integer.valueOf(downloadMessage2.isCache() ? 1 : 2));
                    }
                    C16456c c16456c2 = c16456c;
                    if (c16456c2 != null) {
                        c16456c2.m112686a("m_download_start", c16458e);
                    }
                    C16457d.m112733a().m112745a("m_download_start", c16456c, (InterfaceC16454a) null);
                    if (TextUtils.isEmpty(ResourceManager.getinstance().getResDirFromCampaign(downloadMessage2.getDownloadUrl()))) {
                        ZipDownloadListener zipDownloadListener2 = zipDownloadListener;
                        if (zipDownloadListener2 != null) {
                            zipDownloadListener2.onFailed(downloadMessage2.getDownloadUrl(), "task cancel");
                            return;
                        }
                        return;
                    }
                    ZipDownloadListener zipDownloadListener3 = zipDownloadListener;
                    if (zipDownloadListener3 != null) {
                        zipDownloadListener3.onSuccess(downloadMessage2.getDownloadUrl(), "", downloadMessage2.isCache());
                    }
                }

                @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
                public void onDownloadComplete(DownloadMessage downloadMessage2) throws Throwable {
                    C16489af.m112964a(H5DownLoadManager.TAG, "下载结束，开始解压缩文件： " + downloadMessage2.getDownloadUrl() + " " + downloadMessage2.getDownloadResourceType() + " " + downloadMessage2.getSaveFilePath());
                    try {
                        C16458e c16458e2 = c16458e;
                        if (c16458e2 != null) {
                            c16458e2.m112758a("cache", Integer.valueOf(downloadMessage2.isCache() ? 1 : 2));
                        }
                        C16456c c16456c2 = c16456c;
                        if (c16456c2 != null) {
                            c16456c2.m112686a("m_download_start", c16458e);
                        }
                        C16457d.m112733a().m112745a("m_download_start", c16456c, (InterfaceC16454a) null);
                        if (TextUtils.isEmpty(ResourceManager.getinstance().getResDirFromCampaign(downloadMessage2.getDownloadUrl()))) {
                            MBResourceManager.getInstance().unZip(downloadMessage2.getSaveFilePath(), str3);
                        }
                        String str4 = "";
                        try {
                            str4 = (String) downloadMessage2.getExtra("responseHeaders");
                        } catch (Throwable th) {
                            C16489af.m112967b(H5DownLoadManager.TAG, th.getMessage());
                        }
                        C16489af.m112964a(H5DownLoadManager.TAG, "下载结束，开始解压缩文件，文件解压成功： " + str3);
                        ZipDownloadListener zipDownloadListener2 = zipDownloadListener;
                        if (zipDownloadListener2 != null) {
                            zipDownloadListener2.onSuccess(downloadMessage2.getDownloadUrl(), str4, downloadMessage2.isCache());
                        }
                    } catch (IOException e3) {
                        C16489af.m112964a(H5DownLoadManager.TAG, "下载结束，开始解压缩文件，文件解压失败： " + e3.getMessage());
                        ZipDownloadListener zipDownloadListener3 = zipDownloadListener;
                        if (zipDownloadListener3 != null) {
                            zipDownloadListener3.onFailed(downloadMessage2.getDownloadUrl(), e3.getMessage());
                        }
                    }
                }

                @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
                public void onDownloadError(DownloadMessage downloadMessage2, DownloadError downloadError) {
                    C16489af.m112964a(H5DownLoadManager.TAG, "下载错误： " + downloadMessage2.getDownloadUrl() + " " + downloadMessage2.getDownloadResourceType() + "  " + downloadError.getException().getMessage());
                    C16458e c16458e2 = c16458e;
                    if (c16458e2 != null) {
                        c16458e2.m112758a("cache", Integer.valueOf(downloadMessage2.isCache() ? 1 : 2));
                    }
                    C16456c c16456c2 = c16456c;
                    if (c16456c2 != null) {
                        c16456c2.m112686a("m_download_start", c16458e);
                    }
                    C16457d.m112733a().m112745a("m_download_start", c16456c, (InterfaceC16454a) null);
                    if (TextUtils.isEmpty(ResourceManager.getinstance().getResDirFromCampaign(downloadMessage2.getDownloadUrl()))) {
                        ZipDownloadListener zipDownloadListener2 = zipDownloadListener;
                        if (zipDownloadListener2 != null) {
                            zipDownloadListener2.onFailed(downloadMessage2.getDownloadUrl(), downloadError.getException().getMessage());
                            return;
                        }
                        return;
                    }
                    ZipDownloadListener zipDownloadListener3 = zipDownloadListener;
                    if (zipDownloadListener3 != null) {
                        zipDownloadListener3.onSuccess(downloadMessage2.getDownloadUrl(), "", downloadMessage2.isCache());
                    }
                }

                @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
                public void onDownloadStart(DownloadMessage downloadMessage2) {
                    C16489af.m112964a(H5DownLoadManager.TAG, "开始下载 zip： " + downloadMessage2.getDownloadUrl() + " " + downloadMessage2.getDownloadResourceType());
                }
            }).build().start();
        } catch (Exception unused) {
            if (zipDownloadListener != null) {
                zipDownloadListener.onFailed(str, "zip url is unlawful");
            }
        }
    }

    private void downloadZipByOldDownloadModule(C16456c c16456c, String str, ZipDownloadListener zipDownloadListener) {
        C16458e c16458e = new C16458e();
        c16458e.m112758a("scenes", "1");
        c16458e.m112758a("url", str);
        if (c16456c != null) {
            c16458e.m112758a("resource_type", Integer.valueOf(c16456c.m112691b()));
        }
        try {
            if (TextUtils.isEmpty(this.resourceManager.getResDirFromCampaign(str))) {
                c16458e.m112758a("cache", 2);
                if (this.mResDownloadingMap.containsKey(str)) {
                    DownLoadH5SourceListener downLoadH5SourceListener = this.mResDownloadingMap.get(str);
                    if (downLoadH5SourceListener != null) {
                        downLoadH5SourceListener.setZipDownloadListener(zipDownloadListener);
                    }
                    if (c16456c == null || c16456c.m112690a()) {
                        return;
                    }
                    c16456c.m112686a("m_download_start", c16458e);
                    C16457d.m112733a().m112745a("m_download_start", c16456c, (InterfaceC16454a) null);
                    return;
                }
                DownLoadH5SourceListener downLoadH5SourceListener2 = new DownLoadH5SourceListener(this.mResDownloadingMap, this.resourceManager, zipDownloadListener, str);
                this.mResDownloadingMap.put(str, downLoadH5SourceListener2);
                DownLoadUtils.getSourceCodeFromNetUrl(str, downLoadH5SourceListener2, true);
            } else {
                c16458e.m112758a("cache", 1);
                if (zipDownloadListener != null) {
                    zipDownloadListener.onSuccess(str, "", true);
                }
            }
            if (c16456c == null || c16456c.m112690a()) {
                return;
            }
            c16456c.m112686a("m_download_start", c16458e);
            C16457d.m112733a().m112745a("m_download_start", c16456c, (InterfaceC16454a) null);
        } catch (Exception e3) {
            if (zipDownloadListener != null) {
                zipDownloadListener.onFailed(str, "downloadzip failed");
            }
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    private String getHtmlAddress(String str) {
        HTMLResourceManager hTMLResourceManager = this.htmlResourceManager;
        return hTMLResourceManager != null ? hTMLResourceManager.getHtmlPathFromUrl(str) : str;
    }

    public static H5DownLoadManager getInstance() {
        if (sH5Manager == null) {
            synchronized (H5DownLoadManager.class) {
                try {
                    if (sH5Manager == null) {
                        sH5Manager = new H5DownLoadManager();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sH5Manager;
    }

    private long getPreSaveTimeFromSp(String str) {
        try {
            Object objM113093a = C16497an.m113093a(C16315c.m112030m().m111984c(), SP_ENDING_PAGE_SAVE_TIME + str, 0L);
            if (objM113093a != null && (objM113093a instanceof Long)) {
                return ((Long) objM113093a).longValue();
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        return 0L;
    }

    private void saveSourceContent(String str, String str2) {
        try {
            C16489af.m112969c(TAG, "sourceContent:" + str);
            C16497an.m113094b(C16315c.m112030m().m111984c(), SP_ENDING_PAGE_SOURCE + str2, str);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    private void updateEndingPageSaveTime(String str) {
        try {
            C16497an.m113094b(C16315c.m112030m().m111984c(), SP_ENDING_PAGE_SAVE_TIME + str, Long.valueOf(System.currentTimeMillis()));
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    public void download(C16456c c16456c, String str) {
        download(c16456c, str, null);
    }

    public void download(C16456c c16456c, String str, H5ResDownloadListerInter h5ResDownloadListerInter) {
        if (this.isUseDownloadModule) {
            downloadHTMLByDownloadModule(str, h5ResDownloadListerInter);
        } else {
            downloadHTML(c16456c, str, h5ResDownloadListerInter);
        }
    }

    public void downloadH5Res(C16456c c16456c, String str) {
        downloadH5Res(c16456c, str, null);
    }

    public void downloadH5Res(C16456c c16456c, String str, H5ResDownloadListerInter h5ResDownloadListerInter) {
        C16456c c16456cM112749b = C16457d.m112733a().m112749b(c16456c);
        try {
            if (Patterns.WEB_URL.matcher(str).matches() || URLUtil.isValidUrl(str)) {
                String path = Uri.parse(str).getPath();
                if (!TextUtils.isEmpty(path)) {
                    if (path.toLowerCase().endsWith(".zip")) {
                        downloadZip(c16456cM112749b, str, (ZipDownloadListener) h5ResDownloadListerInter);
                        return;
                    } else {
                        download(c16456cM112749b, str, h5ResDownloadListerInter);
                        return;
                    }
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        if (h5ResDownloadListerInter != null) {
            h5ResDownloadListerInter.onFailed(str, "The URL does not contain a path ");
        }
    }

    public void downloadH5Res(String str, H5ResDownloadListerInter h5ResDownloadListerInter) {
        downloadH5Res(new C16456c(), str, h5ResDownloadListerInter);
    }

    public void downloadZip(C16456c c16456c, String str, ZipDownloadListener zipDownloadListener) {
        if (this.isUseDownloadModule) {
            downloadZipByDownloadModule(c16456c, str, zipDownloadListener);
        } else {
            downloadZipByOldDownloadModule(c16456c, str, zipDownloadListener);
        }
    }

    public String getH5ResAddress(String str) {
        try {
            if (Patterns.WEB_URL.matcher(str).matches() || URLUtil.isValidUrl(str)) {
                Uri uri = Uri.parse(str);
                String path = uri.getPath();
                if (TextUtils.isEmpty(path) || !TextUtils.isEmpty(uri.getQueryParameter("urlDebug"))) {
                    return str;
                }
                return path.toLowerCase().endsWith(".zip") ? getResAddress(str) : getHtmlAddress(str);
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        return str;
    }

    public String getResAddress(String str) {
        ResourceManager resourceManager = this.resourceManager;
        if (resourceManager != null) {
            return resourceManager.getResDirFromCampaign(str);
        }
        return null;
    }

    public String getSourceContentFromSp(String str) {
        try {
            Object objM113093a = C16497an.m113093a(C16315c.m112030m().m111984c(), SP_ENDING_PAGE_SOURCE + str, "");
            if (objM113093a == null || !(objM113093a instanceof String)) {
                return null;
            }
            String str2 = (String) objM113093a;
            if (C16499ap.m113096b(str2)) {
                return str2;
            }
            return null;
        } catch (Exception e3) {
            e3.printStackTrace();
            return null;
        }
    }
}
