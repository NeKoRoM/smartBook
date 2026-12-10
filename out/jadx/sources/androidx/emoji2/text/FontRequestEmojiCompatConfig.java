package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.TypefaceCompatUtil;
import androidx.core.os.TraceCompat;
import androidx.core.provider.FontRequest;
import androidx.core.provider.FontsContractCompat;
import androidx.core.util.Preconditions;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes8.dex */
public class FontRequestEmojiCompatConfig extends EmojiCompat.Config {

    /* JADX INFO: renamed from: k */
    private static final FontProviderHelper f37384k = new FontProviderHelper();

    /* JADX INFO: loaded from: classes7.dex */
    public static class ExponentialBackoffRetryPolicy extends RetryPolicy {

        /* JADX INFO: renamed from: a */
        private final long f37385a;

        /* JADX INFO: renamed from: b */
        private long f37386b;

        @Override // androidx.emoji2.text.FontRequestEmojiCompatConfig.RetryPolicy
        /* JADX INFO: renamed from: a */
        public long mo30488a() {
            if (this.f37386b == 0) {
                this.f37386b = SystemClock.uptimeMillis();
                return 0L;
            }
            long jUptimeMillis = SystemClock.uptimeMillis() - this.f37386b;
            if (jUptimeMillis > this.f37385a) {
                return -1L;
            }
            return Math.min(Math.max(jUptimeMillis, 1000L), this.f37385a - jUptimeMillis);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @RestrictTo
    public static class FontProviderHelper {
        /* JADX INFO: renamed from: a */
        public Typeface m30489a(Context context, FontsContractCompat.FontInfo fontInfo) {
            return FontsContractCompat.m27528a(context, null, new FontsContractCompat.FontInfo[]{fontInfo});
        }

        /* JADX INFO: renamed from: b */
        public FontsContractCompat.FontFamilyResult m30490b(Context context, FontRequest fontRequest) {
            return FontsContractCompat.m27529b(context, null, fontRequest);
        }

        /* JADX INFO: renamed from: c */
        public void m30491c(Context context, Uri uri, ContentObserver contentObserver) {
            context.getContentResolver().registerContentObserver(uri, false, contentObserver);
        }

        /* JADX INFO: renamed from: d */
        public void m30492d(Context context, ContentObserver contentObserver) {
            context.getContentResolver().unregisterContentObserver(contentObserver);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes4.dex */
    static class FontRequestMetadataLoader implements EmojiCompat.MetadataRepoLoader {

        /* JADX INFO: renamed from: a */
        private final Context f37387a;

        /* JADX INFO: renamed from: b */
        private final FontRequest f37388b;

        /* JADX INFO: renamed from: c */
        private final FontProviderHelper f37389c;

        /* JADX INFO: renamed from: d */
        private final Object f37390d = new Object();

        /* JADX INFO: renamed from: e */
        private Handler f37391e;

        /* JADX INFO: renamed from: f */
        private Executor f37392f;

        /* JADX INFO: renamed from: g */
        private ThreadPoolExecutor f37393g;

        /* JADX INFO: renamed from: h */
        private RetryPolicy f37394h;

        /* JADX INFO: renamed from: i */
        EmojiCompat.MetadataRepoLoaderCallback f37395i;

        /* JADX INFO: renamed from: j */
        private ContentObserver f37396j;

        /* JADX INFO: renamed from: k */
        private Runnable f37397k;

        FontRequestMetadataLoader(Context context, FontRequest fontRequest, FontProviderHelper fontProviderHelper) {
            Preconditions.m27671i(context, "Context cannot be null");
            Preconditions.m27671i(fontRequest, "FontRequest cannot be null");
            this.f37387a = context.getApplicationContext();
            this.f37388b = fontRequest;
            this.f37389c = fontProviderHelper;
        }

        /* JADX INFO: renamed from: b */
        private void m30493b() {
            synchronized (this.f37390d) {
                try {
                    this.f37395i = null;
                    ContentObserver contentObserver = this.f37396j;
                    if (contentObserver != null) {
                        this.f37389c.m30492d(this.f37387a, contentObserver);
                        this.f37396j = null;
                    }
                    Handler handler = this.f37391e;
                    if (handler != null) {
                        handler.removeCallbacks(this.f37397k);
                    }
                    this.f37391e = null;
                    ThreadPoolExecutor threadPoolExecutor = this.f37393g;
                    if (threadPoolExecutor != null) {
                        threadPoolExecutor.shutdown();
                    }
                    this.f37392f = null;
                    this.f37393g = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: e */
        private FontsContractCompat.FontInfo m30494e() {
            try {
                FontsContractCompat.FontFamilyResult fontFamilyResultM30490b = this.f37389c.m30490b(this.f37387a, this.f37388b);
                if (fontFamilyResultM30490b.m27533c() == 0) {
                    FontsContractCompat.FontInfo[] fontInfoArrM27532b = fontFamilyResultM30490b.m27532b();
                    if (fontInfoArrM27532b == null || fontInfoArrM27532b.length == 0) {
                        throw new RuntimeException("fetchFonts failed (empty result)");
                    }
                    return fontInfoArrM27532b[0];
                }
                throw new RuntimeException("fetchFonts failed (" + fontFamilyResultM30490b.m27533c() + ")");
            } catch (PackageManager.NameNotFoundException e3) {
                throw new RuntimeException("provider not found", e3);
            }
        }

        /* JADX INFO: renamed from: f */
        private void m30495f(Uri uri, long j3) {
            synchronized (this.f37390d) {
                try {
                    Handler handlerM30398d = this.f37391e;
                    if (handlerM30398d == null) {
                        handlerM30398d = ConcurrencyHelpers.m30398d();
                        this.f37391e = handlerM30398d;
                    }
                    if (this.f37396j == null) {
                        ContentObserver contentObserver = new ContentObserver(handlerM30398d) { // from class: androidx.emoji2.text.FontRequestEmojiCompatConfig.FontRequestMetadataLoader.1
                            @Override // android.database.ContentObserver
                            public void onChange(boolean z2, Uri uri2) {
                                FontRequestMetadataLoader.this.m30497d();
                            }
                        };
                        this.f37396j = contentObserver;
                        this.f37389c.m30491c(this.f37387a, uri, contentObserver);
                    }
                    if (this.f37397k == null) {
                        this.f37397k = new Runnable() { // from class: androidx.emoji2.text.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f37429b.m30497d();
                            }
                        };
                    }
                    handlerM30398d.postDelayed(this.f37397k, j3);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.emoji2.text.EmojiCompat.MetadataRepoLoader
        /* JADX INFO: renamed from: a */
        public void mo30449a(EmojiCompat.MetadataRepoLoaderCallback metadataRepoLoaderCallback) {
            Preconditions.m27671i(metadataRepoLoaderCallback, "LoaderCallback cannot be null");
            synchronized (this.f37390d) {
                this.f37395i = metadataRepoLoaderCallback;
            }
            m30497d();
        }

        /* JADX INFO: renamed from: c */
        void m30496c() {
            synchronized (this.f37390d) {
                try {
                    if (this.f37395i == null) {
                        return;
                    }
                    try {
                        FontsContractCompat.FontInfo fontInfoM30494e = m30494e();
                        int iM27535b = fontInfoM30494e.m27535b();
                        if (iM27535b == 2) {
                            synchronized (this.f37390d) {
                                try {
                                    RetryPolicy retryPolicy = this.f37394h;
                                    if (retryPolicy != null) {
                                        long jMo30488a = retryPolicy.mo30488a();
                                        if (jMo30488a >= 0) {
                                            m30495f(fontInfoM30494e.m27537d(), jMo30488a);
                                            return;
                                        }
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                        if (iM27535b != 0) {
                            throw new RuntimeException("fetchFonts result is not OK. (" + iM27535b + ")");
                        }
                        try {
                            TraceCompat.m27476a("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                            Typeface typefaceM30489a = this.f37389c.m30489a(this.f37387a, fontInfoM30494e);
                            ByteBuffer byteBufferM27179f = TypefaceCompatUtil.m27179f(this.f37387a, null, fontInfoM30494e.m27537d());
                            if (byteBufferM27179f == null || typefaceM30489a == null) {
                                throw new RuntimeException("Unable to open file.");
                            }
                            MetadataRepo metadataRepoM30508b = MetadataRepo.m30508b(typefaceM30489a, byteBufferM27179f);
                            TraceCompat.m27477b();
                            synchronized (this.f37390d) {
                                try {
                                    EmojiCompat.MetadataRepoLoaderCallback metadataRepoLoaderCallback = this.f37395i;
                                    if (metadataRepoLoaderCallback != null) {
                                        metadataRepoLoaderCallback.mo30445b(metadataRepoM30508b);
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                            m30493b();
                        } catch (Throwable th3) {
                            TraceCompat.m27477b();
                            throw th3;
                        }
                    } catch (Throwable th4) {
                        synchronized (this.f37390d) {
                            try {
                                EmojiCompat.MetadataRepoLoaderCallback metadataRepoLoaderCallback2 = this.f37395i;
                                if (metadataRepoLoaderCallback2 != null) {
                                    metadataRepoLoaderCallback2.mo30444a(th4);
                                }
                                m30493b();
                            } catch (Throwable th5) {
                                throw th5;
                            }
                        }
                    }
                } catch (Throwable th6) {
                    throw th6;
                }
            }
        }

        /* JADX INFO: renamed from: d */
        void m30497d() {
            synchronized (this.f37390d) {
                try {
                    if (this.f37395i == null) {
                        return;
                    }
                    if (this.f37392f == null) {
                        ThreadPoolExecutor threadPoolExecutorM30396b = ConcurrencyHelpers.m30396b("emojiCompat");
                        this.f37393g = threadPoolExecutorM30396b;
                        this.f37392f = threadPoolExecutorM30396b;
                    }
                    this.f37392f.execute(new Runnable() { // from class: androidx.emoji2.text.d
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f37428b.m30496c();
                        }
                    });
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: g */
        public void m30498g(Executor executor) {
            synchronized (this.f37390d) {
                this.f37392f = executor;
            }
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    public static abstract class RetryPolicy {
        /* JADX INFO: renamed from: a */
        public abstract long mo30488a();
    }

    public FontRequestEmojiCompatConfig(Context context, FontRequest fontRequest) {
        super(new FontRequestMetadataLoader(context, fontRequest, f37384k));
    }

    /* JADX INFO: renamed from: c */
    public FontRequestEmojiCompatConfig m30487c(Executor executor) {
        ((FontRequestMetadataLoader) m30446a()).m30498g(executor);
        return this;
    }
}
