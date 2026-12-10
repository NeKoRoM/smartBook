package androidx.emoji2.text;

import android.content.Context;
import androidx.annotation.RequiresApi;
import androidx.core.os.TraceCompat;
import androidx.p504lifecycle.AbstractC2380a;
import androidx.p504lifecycle.DefaultLifecycleObserver;
import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.ProcessLifecycleInitializer;
import androidx.startup.AppInitializer;
import androidx.startup.Initializer;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements Initializer<Boolean> {

    /* JADX INFO: loaded from: classes11.dex */
    @RequiresApi
    static class BackgroundDefaultConfig extends EmojiCompat.Config {
        protected BackgroundDefaultConfig(Context context) {
            super(new BackgroundDefaultLoader(context));
            m30447b(1);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @RequiresApi
    static class BackgroundDefaultLoader implements EmojiCompat.MetadataRepoLoader {

        /* JADX INFO: renamed from: a */
        private final Context f37356a;

        BackgroundDefaultLoader(Context context) {
            this.f37356a = context.getApplicationContext();
        }

        @Override // androidx.emoji2.text.EmojiCompat.MetadataRepoLoader
        /* JADX INFO: renamed from: a */
        public void mo30449a(final EmojiCompat.MetadataRepoLoaderCallback metadataRepoLoaderCallback) {
            final ThreadPoolExecutor threadPoolExecutorM30396b = ConcurrencyHelpers.m30396b("EmojiCompatInitializer");
            threadPoolExecutorM30396b.execute(new Runnable() { // from class: androidx.emoji2.text.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f37425b.m30454d(metadataRepoLoaderCallback, threadPoolExecutorM30396b);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void m30454d(final EmojiCompat.MetadataRepoLoaderCallback metadataRepoLoaderCallback, final ThreadPoolExecutor threadPoolExecutor) {
            try {
                FontRequestEmojiCompatConfig fontRequestEmojiCompatConfigM30400a = DefaultEmojiCompatConfig.m30400a(this.f37356a);
                if (fontRequestEmojiCompatConfigM30400a == null) {
                    throw new RuntimeException("EmojiCompat font provider not available on this device.");
                }
                fontRequestEmojiCompatConfigM30400a.m30487c(threadPoolExecutor);
                fontRequestEmojiCompatConfigM30400a.m30446a().mo30449a(new EmojiCompat.MetadataRepoLoaderCallback() { // from class: androidx.emoji2.text.EmojiCompatInitializer.BackgroundDefaultLoader.1
                    @Override // androidx.emoji2.text.EmojiCompat.MetadataRepoLoaderCallback
                    /* JADX INFO: renamed from: a */
                    public void mo30444a(Throwable th) {
                        try {
                            metadataRepoLoaderCallback.mo30444a(th);
                        } finally {
                            threadPoolExecutor.shutdown();
                        }
                    }

                    @Override // androidx.emoji2.text.EmojiCompat.MetadataRepoLoaderCallback
                    /* JADX INFO: renamed from: b */
                    public void mo30445b(MetadataRepo metadataRepo) {
                        try {
                            metadataRepoLoaderCallback.mo30445b(metadataRepo);
                        } finally {
                            threadPoolExecutor.shutdown();
                        }
                    }
                });
            } catch (Throwable th) {
                metadataRepoLoaderCallback.mo30444a(th);
                threadPoolExecutor.shutdown();
            }
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    static class LoadEmojiCompatRunnable implements Runnable {
        LoadEmojiCompatRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                TraceCompat.m27476a("EmojiCompat.EmojiCompatInitializer.run");
                if (EmojiCompat.m30420k()) {
                    EmojiCompat.m30416c().m30428n();
                }
            } finally {
                TraceCompat.m27477b();
            }
        }
    }

    @Override // androidx.startup.Initializer
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Boolean create(Context context) {
        EmojiCompat.m30419j(new BackgroundDefaultConfig(context));
        m30451b(context);
        return Boolean.TRUE;
    }

    /* JADX INFO: renamed from: b */
    void m30451b(Context context) {
        final Lifecycle lifecycle = ((LifecycleOwner) AppInitializer.m40764e(context).m40768f(ProcessLifecycleInitializer.class)).getLifecycle();
        lifecycle.mo31327a(new DefaultLifecycleObserver() { // from class: androidx.emoji2.text.EmojiCompatInitializer.1
            @Override // androidx.p504lifecycle.DefaultLifecycleObserver
            /* JADX INFO: renamed from: K */
            public /* synthetic */ void mo17045K(LifecycleOwner lifecycleOwner) {
                AbstractC2380a.m31504f(this, lifecycleOwner);
            }

            @Override // androidx.p504lifecycle.DefaultLifecycleObserver
            /* JADX INFO: renamed from: g */
            public void mo17047g(LifecycleOwner lifecycleOwner) {
                EmojiCompatInitializer.this.m30452c();
                lifecycle.mo31330d(this);
            }

            @Override // androidx.p504lifecycle.DefaultLifecycleObserver
            /* JADX INFO: renamed from: i */
            public /* synthetic */ void mo17048i(LifecycleOwner lifecycleOwner) {
                AbstractC2380a.m31501c(this, lifecycleOwner);
            }

            @Override // androidx.p504lifecycle.DefaultLifecycleObserver
            /* JADX INFO: renamed from: p */
            public /* synthetic */ void mo17052p(LifecycleOwner lifecycleOwner) {
                AbstractC2380a.m31500b(this, lifecycleOwner);
            }

            @Override // androidx.p504lifecycle.DefaultLifecycleObserver
            /* JADX INFO: renamed from: q */
            public /* synthetic */ void mo17053q(LifecycleOwner lifecycleOwner) {
                AbstractC2380a.m31503e(this, lifecycleOwner);
            }

            @Override // androidx.p504lifecycle.DefaultLifecycleObserver
            /* JADX INFO: renamed from: r */
            public /* synthetic */ void mo17054r(LifecycleOwner lifecycleOwner) {
                AbstractC2380a.m31499a(this, lifecycleOwner);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    void m30452c() {
        ConcurrencyHelpers.m30398d().postDelayed(new LoadEmojiCompatRunnable(), 500L);
    }

    @Override // androidx.startup.Initializer
    public List dependencies() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }
}
