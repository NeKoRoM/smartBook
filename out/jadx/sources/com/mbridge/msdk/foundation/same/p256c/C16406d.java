package com.mbridge.msdk.foundation.same.p256c;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.DownloadError;
import com.mbridge.msdk.foundation.download.DownloadMessage;
import com.mbridge.msdk.foundation.download.DownloadPriority;
import com.mbridge.msdk.foundation.download.DownloadResourceType;
import com.mbridge.msdk.foundation.download.MBDownloadManager;
import com.mbridge.msdk.foundation.download.OnDownloadStateListener;
import com.mbridge.msdk.foundation.download.core.DownloadRequest;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.same.p255b.C16401e;
import com.mbridge.msdk.foundation.same.p255b.EnumC16399c;
import com.mbridge.msdk.foundation.tools.C16487ad;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.io.File;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.c.d */
/* JADX INFO: loaded from: classes11.dex */
public final class C16406d {

    /* JADX INFO: renamed from: a */
    private final ThreadPoolExecutor f123147a;

    /* JADX INFO: renamed from: b */
    private final Handler f123148b;

    /* JADX INFO: renamed from: c */
    private final String f123149c;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.c.d$a */
    /* JADX INFO: loaded from: classes13.dex */
    static final class a {

        /* JADX INFO: renamed from: a */
        private static final C16406d f123155a = new C16406d();
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.c.d$b */
    /* JADX INFO: loaded from: classes2.dex */
    private static final class b implements OnDownloadStateListener<Object> {

        /* JADX INFO: renamed from: a */
        private final ThreadPoolExecutor f123156a;

        /* JADX INFO: renamed from: b */
        private final Handler f123157b;

        /* JADX INFO: renamed from: c */
        private final String f123158c;

        /* JADX INFO: renamed from: d */
        private final String f123159d;

        /* JADX INFO: renamed from: e */
        private final InterfaceC16409g f123160e;

        /* JADX INFO: renamed from: f */
        private final String f123161f;

        /* JADX INFO: renamed from: g */
        private final InterfaceC16405c f123162g;

        public b(Handler handler, ThreadPoolExecutor threadPoolExecutor, String str, String str2, String str3, InterfaceC16409g interfaceC16409g, InterfaceC16405c interfaceC16405c) {
            this.f123157b = handler;
            this.f123156a = threadPoolExecutor;
            this.f123161f = str;
            this.f123158c = str2;
            this.f123159d = str3;
            this.f123160e = interfaceC16409g;
            this.f123162g = interfaceC16405c;
        }

        /* JADX INFO: renamed from: a */
        private Bitmap m112529a(Bitmap bitmap, InterfaceC16409g interfaceC16409g) {
            if (interfaceC16409g == null) {
                return bitmap;
            }
            try {
                return interfaceC16409g.m112536a(bitmap);
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112968b("CommonImageLoaderRefactor", "handlerImageTransformation error", e3);
                }
                return bitmap;
            }
        }

        /* JADX INFO: renamed from: a */
        static /* synthetic */ void m112530a(b bVar) {
            if (bVar.f123162g == null) {
                return;
            }
            try {
                Bitmap bitmapM112524d = C16406d.m112524d(bVar.f123158c + bVar.f123159d);
                if (bitmapM112524d == null) {
                    bVar.m112531a("bitmap decode failed");
                } else {
                    final Bitmap bitmapM112529a = bVar.m112529a(bitmapM112524d, bVar.f123160e);
                    if (bitmapM112529a == null) {
                        bVar.m112531a("bitmap transformation failed");
                    } else if (bVar.f123162g != null) {
                        bVar.f123157b.post(new Runnable() { // from class: com.mbridge.msdk.foundation.same.c.d.b.3
                            @Override // java.lang.Runnable
                            public final void run() {
                                try {
                                    b.this.f123162g.onSuccessLoad(bitmapM112529a, b.this.f123161f);
                                } catch (Exception e3) {
                                    if (MBridgeConstans.DEBUG) {
                                        C16489af.m112968b("CommonImageLoaderRefactor", "callbackForSuccess error", e3);
                                    }
                                }
                            }
                        });
                    }
                }
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112964a("CommonImageLoaderRefactor", "onDownloadComplete decodeBitmap error = " + e3.getLocalizedMessage());
                }
                bVar.m112531a("bitmap decode failed");
            }
        }

        /* JADX INFO: renamed from: a */
        private void m112531a(final String str) {
            if (this.f123162g == null) {
                return;
            }
            this.f123157b.post(new Runnable() { // from class: com.mbridge.msdk.foundation.same.c.d.b.2
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        b.this.f123162g.onFailedLoad(b.this.f123161f, str);
                    } catch (Exception e3) {
                        if (MBridgeConstans.DEBUG) {
                            C16489af.m112968b("CommonImageLoaderRefactor", "callbackForFailed error", e3);
                        }
                    }
                }
            });
        }

        @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
        public final void onCancelDownload(DownloadMessage<Object> downloadMessage) {
        }

        @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
        public final void onDownloadComplete(DownloadMessage<Object> downloadMessage) {
            File file;
            if (MBridgeConstans.DEBUG) {
                C16489af.m112964a("CommonImageLoaderRefactor", "onDownloadComplete imageUrl = " + this.f123161f + " imagePath = " + this.f123158c + this.f123159d);
                try {
                    file = new File(this.f123158c + this.f123159d);
                } catch (Exception e3) {
                    if (MBridgeConstans.DEBUG) {
                        C16489af.m112968b("CommonImageLoaderRefactor", "onDownloadComplete error", e3);
                    }
                    file = null;
                }
                if (file != null && file.isFile() && file.exists()) {
                    C16489af.m112964a("CommonImageLoaderRefactor", "onDownloadComplete file size = " + file.length());
                } else {
                    C16489af.m112967b("CommonImageLoaderRefactor", "onDownloadComplete file not exist");
                }
            }
            this.f123156a.execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.c.d.b.1
                @Override // java.lang.Runnable
                public final void run() {
                    b.m112530a(b.this);
                }
            });
        }

        @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
        public final void onDownloadError(DownloadMessage<Object> downloadMessage, DownloadError downloadError) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112964a("CommonImageLoaderRefactor", "onDownloadError imageUrl = " + downloadError.getException().getLocalizedMessage());
            }
            m112531a(downloadError.getException().getLocalizedMessage());
        }

        @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
        public final void onDownloadStart(DownloadMessage<Object> downloadMessage) {
        }
    }

    private C16406d() {
        this.f123148b = new Handler(Looper.getMainLooper());
        this.f123149c = C16401e.m112503a(EnumC16399c.MBRIDGE_700_IMG) + File.separator;
        this.f123147a = C16408f.m112535a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public DownloadRequest<?> m112522a(String str, String str2, InterfaceC16409g interfaceC16409g, InterfaceC16405c interfaceC16405c) {
        try {
            return MBDownloadManager.getInstance().download(new DownloadMessage<>(new Object(), str2, str, 100, DownloadResourceType.DOWNLOAD_RESOURCE_TYPE_IMAGE)).withReadTimeout(C16393a.f123097u).withConnectTimeout(C16393a.f123096t).withWriteTimeout(C16393a.f123095s).withDownloadPriority(DownloadPriority.LOW).withHttpRetryCounter(1).withDirectoryPathInternal(this.f123149c).withDownloadStateListener(new b(this.f123148b, this.f123147a, str2, this.f123149c, str, interfaceC16409g, interfaceC16405c)).with("download_scene", "download_image").withProgressStateListener(null).withTimeout(ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS).with("do_us_fi_re", Boolean.FALSE.toString()).build();
        } catch (Exception e3) {
            if (!MBridgeConstans.DEBUG) {
                return null;
            }
            C16489af.m112968b("CommonImageLoaderRefactor", "createDownloadRequest error", e3);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static Bitmap m112524d(String str) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        options.inJustDecodeBounds = false;
        options.inPurgeable = true;
        options.inInputShareable = true;
        options.inDither = true;
        return BitmapFactory.decodeFile(str, options);
    }

    /* JADX INFO: renamed from: a */
    public final Bitmap m112525a(String str) {
        if (MBridgeConstans.DEBUG) {
            C16489af.m112964a("CommonImageLoaderRefactor", "getImageBitmapByUrl imageUrl = " + str);
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String str2 = this.f123149c + C16487ad.m112955c(str);
        File file = new File(str2);
        if (file.isFile() && file.exists()) {
            try {
                return m112524d(str2);
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112968b("CommonImageLoaderRefactor", "getImageBitmapByUrl error", e3);
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m112526a(final String str, final InterfaceC16409g interfaceC16409g, final InterfaceC16405c interfaceC16405c) {
        try {
            this.f123147a.execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.c.d.1
                @Override // java.lang.Runnable
                public final void run() {
                    DownloadRequest downloadRequestM112522a = C16406d.this.m112522a(C16487ad.m112955c(str), str, interfaceC16409g, interfaceC16405c);
                    if (downloadRequestM112522a != null) {
                        downloadRequestM112522a.start();
                        return;
                    }
                    if (MBridgeConstans.DEBUG) {
                        C16489af.m112967b("CommonImageLoaderRefactor", "createDownloadRequest error");
                    }
                    if (interfaceC16405c == null) {
                        return;
                    }
                    C16406d.this.f123148b.post(new Runnable() { // from class: com.mbridge.msdk.foundation.same.c.d.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            interfaceC16405c.onFailedLoad("create download request error", str);
                        }
                    });
                }
            });
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112968b("CommonImageLoaderRefactor", "loadImage error", e3);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m112527b(String str) {
        File file;
        if (MBridgeConstans.DEBUG) {
            C16489af.m112964a("CommonImageLoaderRefactor", "isImageFileExists imageUrl = " + str);
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            try {
                file = new File(this.f123149c + C16487ad.m112955c(str));
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112968b("CommonImageLoaderRefactor", "isImageFileExists error", e3);
                }
                file = null;
            }
            return file != null && file.isFile() && file.exists();
        } catch (Exception e4) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112968b("CommonImageLoaderRefactor", "isImageFileExists error", e4);
            }
            return false;
        }
    }
}
