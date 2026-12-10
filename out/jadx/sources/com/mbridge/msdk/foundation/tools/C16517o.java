package com.mbridge.msdk.foundation.tools;

import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.DownloadError;
import com.mbridge.msdk.foundation.download.DownloadMessage;
import com.mbridge.msdk.foundation.download.DownloadPriority;
import com.mbridge.msdk.foundation.download.DownloadResourceType;
import com.mbridge.msdk.foundation.download.MBDownloadManager;
import com.mbridge.msdk.foundation.download.OnDownloadStateListener;
import com.mbridge.msdk.foundation.download.resource.MBResourceManager;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.same.p255b.C16401e;
import com.mbridge.msdk.foundation.same.p255b.EnumC16399c;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.o */
/* JADX INFO: loaded from: classes11.dex */
public final class C16517o {

    /* JADX INFO: renamed from: a */
    static final List<String> f123628a;

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.o$a */
    /* JADX INFO: loaded from: classes2.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo113149a(String str, DownloadError downloadError);

        /* JADX INFO: renamed from: a */
        void mo113150a(String str, String str2, String str3, String str4, boolean z2);
    }

    static {
        ArrayList arrayList = new ArrayList(4);
        f123628a = arrayList;
        arrayList.add("mbridge_splash_native_template_v_v1.xml");
        arrayList.add("mbridge_splash_native_template_h_v1.xml");
    }

    /* JADX INFO: renamed from: a */
    public static String m113144a(int i3, String str, String str2) {
        String strM113147b;
        if (TextUtils.isEmpty(str2)) {
            return "";
        }
        try {
            strM113147b = m113147b(i3, str, str2);
        } catch (Exception unused) {
            strM113147b = "";
        }
        String str3 = C16401e.m112503a(EnumC16399c.MBRIDGE_700_XML) + File.separator;
        File file = null;
        try {
            if (!TextUtils.isEmpty(strM113147b)) {
                file = new File(str3, strM113147b);
            }
        } catch (Exception unused2) {
        }
        if (file == null || !file.exists()) {
            file = new File(str3 + File.separator + strM113147b.replace(".xml", ""), strM113147b);
        }
        return file.getPath();
    }

    /* JADX INFO: renamed from: a */
    public static String m113145a(String str) {
        String strM113148b;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            String queryParameter = Uri.parse(str).getQueryParameter(MBridgeConstans.DYNAMIC_VIEW_KEY_NATMP);
            if (!TextUtils.isEmpty(queryParameter) && !queryParameter.equals("1")) {
                return "";
            }
        } catch (Throwable unused) {
        }
        try {
            strM113148b = m113148b(str);
        } catch (Exception unused2) {
            strM113148b = "";
        }
        if (TextUtils.isEmpty(strM113148b)) {
            return "";
        }
        try {
            final String str2 = C16401e.m112503a(EnumC16399c.MBRIDGE_700_XML) + File.separator;
            File file = new File(str2, strM113148b);
            if (file.isFile() && file.exists()) {
                return file.getPath();
            }
            String path = new URL(str).getPath();
            final String strSubstring = path.substring(path.lastIndexOf(47) + 1);
            MBDownloadManager.getInstance().download(new DownloadMessage<>(new Object(), str, strSubstring, 100, DownloadResourceType.DOWNLOAD_RESOURCE_TYPE_OTHER)).withReadTimeout(C16393a.f123097u).withConnectTimeout(C16393a.f123091o).with("download_scene", "download_dynamic_view").withWriteTimeout(C16393a.f123095s).withTimeout(ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS).withDownloadPriority(DownloadPriority.MEDIUM).withHttpRetryCounter(1).withDirectoryPathInternal(str2).withDownloadStateListener(new OnDownloadStateListener() { // from class: com.mbridge.msdk.foundation.tools.o.2
                @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
                public final void onCancelDownload(DownloadMessage downloadMessage) {
                }

                @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
                public final void onDownloadComplete(DownloadMessage downloadMessage) throws Throwable {
                    try {
                        MBResourceManager.getInstance().unZip(str2 + File.separator + strSubstring, str2);
                    } catch (Exception unused3) {
                    }
                }

                @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
                public final void onDownloadError(DownloadMessage downloadMessage, DownloadError downloadError) {
                }

                @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
                public final void onDownloadStart(DownloadMessage downloadMessage) {
                }
            }).build().start();
            return "";
        } catch (Exception unused3) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x008c, code lost:
    
        if (r21 != 5) goto L35;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m113146a(int i3, String str, final String str2, final a aVar, CampaignEx campaignEx) {
        String strM113147b;
        String path;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            strM113147b = m113147b(i3, str, str2);
        } catch (Exception unused) {
            strM113147b = "";
        }
        final String str3 = C16401e.m112503a(EnumC16399c.MBRIDGE_700_XML) + File.separator;
        File file = null;
        try {
            if (!TextUtils.isEmpty(strM113147b)) {
                file = new File(str3, strM113147b);
            }
        } catch (Exception unused2) {
        }
        if (file == null || !file.exists()) {
            file = new File(str3 + File.separator + strM113147b.replace(".xml", ""), strM113147b);
        }
        try {
            path = file.exists() ? file.getPath() : "";
        } catch (Exception unused3) {
        }
        C16458e c16458e = new C16458e();
        c16458e.m112758a("scenes", "1");
        c16458e.m112758a("url", str2);
        try {
            try {
                try {
                    try {
                        if (i3 != 0) {
                            if (i3 == 1) {
                                c16458e.m112758a("resource_type", 2);
                            } else if (i3 == 2) {
                                c16458e.m112758a("resource_type", 3);
                            }
                            if (TextUtils.isEmpty(path) && !TextUtils.isEmpty(strM113147b)) {
                                if (aVar != null) {
                                    try {
                                        aVar.mo113150a(str2, path, strM113147b, null, true);
                                    } catch (Exception e3) {
                                        C16489af.m112967b("DynamicViewResourceManager", e3.getMessage());
                                    }
                                    try {
                                        c16458e.m112758a("cache", 1);
                                        C16457d.m112733a().m112742a("m_download_start", campaignEx, c16458e);
                                        return;
                                    } catch (Exception unused4) {
                                        return;
                                    }
                                }
                                return;
                            }
                            String path2 = new URL(str2).getPath();
                            final String strSubstring = path2.substring(path2.lastIndexOf(47) + 1);
                            final String strReplace = strSubstring.replace(".zip", "");
                            C16489af.m112964a("test_zip_download ", "start download path： " + str3 + strSubstring);
                            DownloadMessage<?> downloadMessage = new DownloadMessage<>(campaignEx, str2, strSubstring, 100, DownloadResourceType.DOWNLOAD_RESOURCE_TYPE_OTHER);
                            downloadMessage.addExtra("resource_type", Integer.valueOf(i3));
                            MBDownloadManager.getInstance().download(downloadMessage).withReadTimeout(C16393a.f123097u).withConnectTimeout(C16393a.f123096t).withTimeout(ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS).withWriteTimeout(C16393a.f123095s).with("download_scene", "download_dynamic_view").withDownloadPriority(DownloadPriority.MEDIUM).withHttpRetryCounter(1).withDirectoryPathInternal(str3).withDownloadStateListener(new OnDownloadStateListener() { // from class: com.mbridge.msdk.foundation.tools.o.1
                                @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
                                public final void onCancelDownload(DownloadMessage downloadMessage2) {
                                }

                                @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
                                public final void onDownloadComplete(DownloadMessage downloadMessage2) throws Throwable {
                                    try {
                                        String str4 = str3 + File.separator + strSubstring;
                                        String str5 = str3;
                                        MBResourceManager.getInstance().unZip(str4, str5);
                                        if (aVar != null) {
                                            String str6 = "";
                                            if (downloadMessage2 != null) {
                                                try {
                                                    str6 = (String) downloadMessage2.getExtra("responseHeaders");
                                                } catch (Throwable th) {
                                                    C16489af.m112967b("DynamicViewResourceManager", th.getMessage());
                                                }
                                            }
                                            try {
                                                aVar.mo113150a(str2, str5, strReplace, str6, false);
                                            } catch (Exception e4) {
                                                C16489af.m112967b("DynamicViewResourceManager", e4.getMessage());
                                            }
                                        }
                                    } catch (Exception unused5) {
                                    }
                                }

                                @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
                                public final void onDownloadError(DownloadMessage downloadMessage2, DownloadError downloadError) {
                                    a aVar2 = aVar;
                                    if (aVar2 != null) {
                                        try {
                                            aVar2.mo113149a(str2, downloadError);
                                        } catch (Exception e4) {
                                            C16489af.m112967b("DynamicViewResourceManager", e4.getMessage());
                                        }
                                    }
                                }

                                @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
                                public final void onDownloadStart(DownloadMessage downloadMessage2) {
                                }
                            }).build().start();
                            c16458e.m112758a("cache", 2);
                            C16457d.m112733a().m112742a("m_download_start", campaignEx, c16458e);
                            return;
                        }
                        c16458e.m112758a("resource_type", 1);
                        c16458e.m112758a("cache", 2);
                        C16457d.m112733a().m112742a("m_download_start", campaignEx, c16458e);
                        return;
                    } catch (Exception unused5) {
                        return;
                    }
                    DownloadMessage<?> downloadMessage2 = new DownloadMessage<>(campaignEx, str2, strSubstring, 100, DownloadResourceType.DOWNLOAD_RESOURCE_TYPE_OTHER);
                    downloadMessage2.addExtra("resource_type", Integer.valueOf(i3));
                    MBDownloadManager.getInstance().download(downloadMessage2).withReadTimeout(C16393a.f123097u).withConnectTimeout(C16393a.f123096t).withTimeout(ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS).withWriteTimeout(C16393a.f123095s).with("download_scene", "download_dynamic_view").withDownloadPriority(DownloadPriority.MEDIUM).withHttpRetryCounter(1).withDirectoryPathInternal(str3).withDownloadStateListener(new OnDownloadStateListener() { // from class: com.mbridge.msdk.foundation.tools.o.1
                        @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
                        public final void onCancelDownload(DownloadMessage downloadMessage3) {
                        }

                        @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
                        public final void onDownloadComplete(DownloadMessage downloadMessage3) throws Throwable {
                            try {
                                String str4 = str3 + File.separator + strSubstring;
                                String str5 = str3;
                                MBResourceManager.getInstance().unZip(str4, str5);
                                if (aVar != null) {
                                    String str6 = "";
                                    if (downloadMessage3 != null) {
                                        try {
                                            str6 = (String) downloadMessage3.getExtra("responseHeaders");
                                        } catch (Throwable th) {
                                            C16489af.m112967b("DynamicViewResourceManager", th.getMessage());
                                        }
                                    }
                                    try {
                                        aVar.mo113150a(str2, str5, strReplace, str6, false);
                                    } catch (Exception e4) {
                                        C16489af.m112967b("DynamicViewResourceManager", e4.getMessage());
                                    }
                                }
                            } catch (Exception unused6) {
                            }
                        }

                        @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
                        public final void onDownloadError(DownloadMessage downloadMessage3, DownloadError downloadError) {
                            a aVar2 = aVar;
                            if (aVar2 != null) {
                                try {
                                    aVar2.mo113149a(str2, downloadError);
                                } catch (Exception e4) {
                                    C16489af.m112967b("DynamicViewResourceManager", e4.getMessage());
                                }
                            }
                        }

                        @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
                        public final void onDownloadStart(DownloadMessage downloadMessage3) {
                        }
                    }).build().start();
                } catch (Exception e4) {
                    e = e4;
                    C16489af.m112967b("DynamicViewResourceManager", e.getMessage());
                }
            } catch (Exception unused6) {
            }
            String path3 = new URL(str2).getPath();
            final String strSubstring2 = path3.substring(path3.lastIndexOf(47) + 1);
            final String strReplace2 = strSubstring2.replace(".zip", "");
            C16489af.m112964a("test_zip_download ", "start download path： " + str3 + strSubstring2);
        } catch (Exception e5) {
            e = e5;
        }
        if (TextUtils.isEmpty(path)) {
        }
    }

    /* JADX INFO: renamed from: b */
    private static String m113147b(int i3, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return "";
        }
        try {
            String path = new URL(str2).getPath();
            String strSubstring = path.substring(path.lastIndexOf(47) + 1);
            return !TextUtils.isEmpty(strSubstring) ? strSubstring.replace(".zip", "") : "";
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static String m113148b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            String path = new URL(str).getPath();
            String strSubstring = path.substring(path.lastIndexOf(47) + 1);
            if (TextUtils.isEmpty(strSubstring)) {
                return "";
            }
            String strReplace = strSubstring.replace(".zip", "");
            List<String> list = f123628a;
            return (list == null || list.contains(strReplace)) ? "" : strReplace;
        } catch (Exception unused) {
            return "";
        }
    }
}
