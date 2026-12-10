package androidx.emoji2.text;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.annotation.AnyThread;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.collection.ArraySet;
import androidx.core.util.Preconditions;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes5.dex */
@AnyThread
public class EmojiCompat {

    /* JADX INFO: renamed from: o */
    private static final Object f37320o = new Object();

    /* JADX INFO: renamed from: p */
    private static final Object f37321p = new Object();

    /* JADX INFO: renamed from: q */
    private static volatile EmojiCompat f37322q;

    /* JADX INFO: renamed from: b */
    private final Set f37324b;

    /* JADX INFO: renamed from: e */
    private final CompatInternal f37327e;

    /* JADX INFO: renamed from: f */
    final MetadataRepoLoader f37328f;

    /* JADX INFO: renamed from: g */
    private final SpanFactory f37329g;

    /* JADX INFO: renamed from: h */
    final boolean f37330h;

    /* JADX INFO: renamed from: i */
    final boolean f37331i;

    /* JADX INFO: renamed from: j */
    final int[] f37332j;

    /* JADX INFO: renamed from: k */
    private final boolean f37333k;

    /* JADX INFO: renamed from: l */
    private final int f37334l;

    /* JADX INFO: renamed from: m */
    private final int f37335m;

    /* JADX INFO: renamed from: n */
    private final GlyphChecker f37336n;

    /* JADX INFO: renamed from: a */
    private final ReadWriteLock f37323a = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: c */
    private volatile int f37325c = 3;

    /* JADX INFO: renamed from: d */
    private final Handler f37326d = new Handler(Looper.getMainLooper());

    /* JADX INFO: loaded from: classes7.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface CodepointSequenceMatchResult {
    }

    /* JADX INFO: loaded from: classes.dex */
    private static class CompatInternal {

        /* JADX INFO: renamed from: a */
        final EmojiCompat f37337a;

        CompatInternal(EmojiCompat emojiCompat) {
            this.f37337a = emojiCompat;
        }

        /* JADX INFO: renamed from: a */
        int mo30438a(CharSequence charSequence, int i3) {
            return -1;
        }

        /* JADX INFO: renamed from: b */
        int mo30439b(CharSequence charSequence, int i3) {
            return -1;
        }

        /* JADX INFO: renamed from: c */
        void mo30440c() {
            this.f37337a.m30430q();
        }

        /* JADX INFO: renamed from: d */
        CharSequence mo30441d(CharSequence charSequence, int i3, int i4, int i5, boolean z2) {
            return charSequence;
        }

        /* JADX INFO: renamed from: e */
        void mo30442e(EditorInfo editorInfo) {
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @RequiresApi
    private static final class CompatInternal19 extends CompatInternal {

        /* JADX INFO: renamed from: b */
        private volatile EmojiProcessor f37338b;

        /* JADX INFO: renamed from: c */
        private volatile MetadataRepo f37339c;

        CompatInternal19(EmojiCompat emojiCompat) {
            super(emojiCompat);
        }

        @Override // androidx.emoji2.text.EmojiCompat.CompatInternal
        /* JADX INFO: renamed from: a */
        int mo30438a(CharSequence charSequence, int i3) {
            return this.f37338b.m30467b(charSequence, i3);
        }

        @Override // androidx.emoji2.text.EmojiCompat.CompatInternal
        /* JADX INFO: renamed from: b */
        int mo30439b(CharSequence charSequence, int i3) {
            return this.f37338b.m30468c(charSequence, i3);
        }

        @Override // androidx.emoji2.text.EmojiCompat.CompatInternal
        /* JADX INFO: renamed from: c */
        void mo30440c() {
            try {
                this.f37337a.f37328f.mo30449a(new MetadataRepoLoaderCallback() { // from class: androidx.emoji2.text.EmojiCompat.CompatInternal19.1
                    @Override // androidx.emoji2.text.EmojiCompat.MetadataRepoLoaderCallback
                    /* JADX INFO: renamed from: a */
                    public void mo30444a(Throwable th) {
                        CompatInternal19.this.f37337a.m30429p(th);
                    }

                    @Override // androidx.emoji2.text.EmojiCompat.MetadataRepoLoaderCallback
                    /* JADX INFO: renamed from: b */
                    public void mo30445b(MetadataRepo metadataRepo) {
                        CompatInternal19.this.m30443f(metadataRepo);
                    }
                });
            } catch (Throwable th) {
                this.f37337a.m30429p(th);
            }
        }

        @Override // androidx.emoji2.text.EmojiCompat.CompatInternal
        /* JADX INFO: renamed from: d */
        CharSequence mo30441d(CharSequence charSequence, int i3, int i4, int i5, boolean z2) {
            return this.f37338b.m30469j(charSequence, i3, i4, i5, z2);
        }

        @Override // androidx.emoji2.text.EmojiCompat.CompatInternal
        /* JADX INFO: renamed from: e */
        void mo30442e(EditorInfo editorInfo) {
            editorInfo.extras.putInt("android.support.text.emoji.emojiCompat_metadataVersion", this.f37339c.m30511e());
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", this.f37337a.f37330h);
        }

        /* JADX INFO: renamed from: f */
        void m30443f(MetadataRepo metadataRepo) {
            if (metadataRepo == null) {
                this.f37337a.m30429p(new IllegalArgumentException("metadataRepo cannot be null"));
                return;
            }
            this.f37339c = metadataRepo;
            MetadataRepo metadataRepo2 = this.f37339c;
            SpanFactory spanFactory = this.f37337a.f37329g;
            GlyphChecker glyphChecker = this.f37337a.f37336n;
            EmojiCompat emojiCompat = this.f37337a;
            this.f37338b = new EmojiProcessor(metadataRepo2, spanFactory, glyphChecker, emojiCompat.f37331i, emojiCompat.f37332j, EmojiExclusions.m30456a());
            this.f37337a.m30430q();
        }
    }

    public static abstract class Config {

        /* JADX INFO: renamed from: a */
        final MetadataRepoLoader f37341a;

        /* JADX INFO: renamed from: b */
        SpanFactory f37342b;

        /* JADX INFO: renamed from: c */
        boolean f37343c;

        /* JADX INFO: renamed from: d */
        boolean f37344d;

        /* JADX INFO: renamed from: e */
        int[] f37345e;

        /* JADX INFO: renamed from: f */
        Set f37346f;

        /* JADX INFO: renamed from: g */
        boolean f37347g;

        /* JADX INFO: renamed from: h */
        int f37348h = -16711936;

        /* JADX INFO: renamed from: i */
        int f37349i = 0;

        /* JADX INFO: renamed from: j */
        GlyphChecker f37350j = new DefaultGlyphChecker();

        protected Config(MetadataRepoLoader metadataRepoLoader) {
            Preconditions.m27671i(metadataRepoLoader, "metadataLoader cannot be null.");
            this.f37341a = metadataRepoLoader;
        }

        /* JADX INFO: renamed from: a */
        protected final MetadataRepoLoader m30446a() {
            return this.f37341a;
        }

        /* JADX INFO: renamed from: b */
        public Config m30447b(int i3) {
            this.f37349i = i3;
            return this;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @RestrictTo
    public static class DefaultSpanFactory implements SpanFactory {
        @Override // androidx.emoji2.text.EmojiCompat.SpanFactory
        /* JADX INFO: renamed from: a */
        public EmojiSpan mo30448a(TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
            return new TypefaceEmojiSpan(typefaceEmojiRasterizer);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    public interface GlyphChecker {
        /* JADX INFO: renamed from: a */
        boolean mo30413a(CharSequence charSequence, int i3, int i4, int i5);
    }

    /* JADX INFO: loaded from: classes7.dex */
    public static abstract class InitCallback {
        /* JADX INFO: renamed from: a */
        public void mo1817a(Throwable th) {
        }

        /* JADX INFO: renamed from: b */
        public void mo1818b() {
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static class ListenerDispatcher implements Runnable {

        /* JADX INFO: renamed from: b */
        private final List f37351b;

        /* JADX INFO: renamed from: c */
        private final Throwable f37352c;

        /* JADX INFO: renamed from: d */
        private final int f37353d;

        ListenerDispatcher(InitCallback initCallback, int i3) {
            this(Arrays.asList((InitCallback) Preconditions.m27671i(initCallback, "initCallback cannot be null")), i3, null);
        }

        ListenerDispatcher(Collection collection, int i3) {
            this(collection, i3, null);
        }

        ListenerDispatcher(Collection collection, int i3, Throwable th) {
            Preconditions.m27671i(collection, "initCallbacks cannot be null");
            this.f37351b = new ArrayList(collection);
            this.f37353d = i3;
            this.f37352c = th;
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.f37351b.size();
            int i3 = 0;
            if (this.f37353d != 1) {
                while (i3 < size) {
                    ((InitCallback) this.f37351b.get(i3)).mo1817a(this.f37352c);
                    i3++;
                }
            } else {
                while (i3 < size) {
                    ((InitCallback) this.f37351b.get(i3)).mo1818b();
                    i3++;
                }
            }
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface LoadStrategy {
    }

    public interface MetadataRepoLoader {
        /* JADX INFO: renamed from: a */
        void mo30449a(MetadataRepoLoaderCallback metadataRepoLoaderCallback);
    }

    /* JADX INFO: loaded from: classes7.dex */
    public static abstract class MetadataRepoLoaderCallback {
        /* JADX INFO: renamed from: a */
        public abstract void mo30444a(Throwable th);

        /* JADX INFO: renamed from: b */
        public abstract void mo30445b(MetadataRepo metadataRepo);
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface ReplaceStrategy {
    }

    /* JADX INFO: loaded from: classes13.dex */
    public interface SpanFactory {
        /* JADX INFO: renamed from: a */
        EmojiSpan mo30448a(TypefaceEmojiRasterizer typefaceEmojiRasterizer);
    }

    private EmojiCompat(Config config) {
        this.f37330h = config.f37343c;
        this.f37331i = config.f37344d;
        this.f37332j = config.f37345e;
        this.f37333k = config.f37347g;
        this.f37334l = config.f37348h;
        this.f37328f = config.f37341a;
        this.f37335m = config.f37349i;
        this.f37336n = config.f37350j;
        ArraySet arraySet = new ArraySet();
        this.f37324b = arraySet;
        SpanFactory spanFactory = config.f37342b;
        this.f37329g = spanFactory == null ? new DefaultSpanFactory() : spanFactory;
        Set set = config.f37346f;
        if (set != null && !set.isEmpty()) {
            arraySet.addAll(config.f37346f);
        }
        this.f37327e = new CompatInternal19(this);
        m30422o();
    }

    /* JADX INFO: renamed from: c */
    public static EmojiCompat m30416c() {
        EmojiCompat emojiCompat;
        synchronized (f37320o) {
            emojiCompat = f37322q;
            Preconditions.m27673k(emojiCompat != null, "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
        }
        return emojiCompat;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m30417h(InputConnection inputConnection, Editable editable, int i3, int i4, boolean z2) {
        return EmojiProcessor.m30460d(inputConnection, editable, i3, i4, z2);
    }

    /* JADX INFO: renamed from: i */
    public static boolean m30418i(Editable editable, int i3, KeyEvent keyEvent) {
        return EmojiProcessor.m30461e(editable, i3, keyEvent);
    }

    /* JADX INFO: renamed from: j */
    public static EmojiCompat m30419j(Config config) {
        EmojiCompat emojiCompat = f37322q;
        if (emojiCompat == null) {
            synchronized (f37320o) {
                try {
                    emojiCompat = f37322q;
                    if (emojiCompat == null) {
                        emojiCompat = new EmojiCompat(config);
                        f37322q = emojiCompat;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return emojiCompat;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m30420k() {
        return f37322q != null;
    }

    /* JADX INFO: renamed from: m */
    private boolean m30421m() {
        return m30426g() == 1;
    }

    /* JADX INFO: renamed from: o */
    private void m30422o() {
        this.f37323a.writeLock().lock();
        try {
            if (this.f37335m == 0) {
                this.f37325c = 0;
            }
            this.f37323a.writeLock().unlock();
            if (m30426g() == 0) {
                this.f37327e.mo30440c();
            }
        } catch (Throwable th) {
            this.f37323a.writeLock().unlock();
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    public int m30423d(CharSequence charSequence, int i3) {
        return this.f37327e.mo30438a(charSequence, i3);
    }

    /* JADX INFO: renamed from: e */
    public int m30424e() {
        return this.f37334l;
    }

    /* JADX INFO: renamed from: f */
    public int m30425f(CharSequence charSequence, int i3) {
        return this.f37327e.mo30439b(charSequence, i3);
    }

    /* JADX INFO: renamed from: g */
    public int m30426g() {
        this.f37323a.readLock().lock();
        try {
            return this.f37325c;
        } finally {
            this.f37323a.readLock().unlock();
        }
    }

    /* JADX INFO: renamed from: l */
    public boolean m30427l() {
        return this.f37333k;
    }

    /* JADX INFO: renamed from: n */
    public void m30428n() {
        Preconditions.m27673k(this.f37335m == 1, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        if (m30421m()) {
            return;
        }
        this.f37323a.writeLock().lock();
        try {
            if (this.f37325c == 0) {
                this.f37323a.writeLock().unlock();
                return;
            }
            this.f37325c = 0;
            this.f37323a.writeLock().unlock();
            this.f37327e.mo30440c();
        } catch (Throwable th) {
            this.f37323a.writeLock().unlock();
            throw th;
        }
    }

    /* JADX INFO: renamed from: p */
    void m30429p(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f37323a.writeLock().lock();
        try {
            this.f37325c = 2;
            arrayList.addAll(this.f37324b);
            this.f37324b.clear();
            this.f37323a.writeLock().unlock();
            this.f37326d.post(new ListenerDispatcher(arrayList, this.f37325c, th));
        } catch (Throwable th2) {
            this.f37323a.writeLock().unlock();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: q */
    void m30430q() {
        ArrayList arrayList = new ArrayList();
        this.f37323a.writeLock().lock();
        try {
            this.f37325c = 1;
            arrayList.addAll(this.f37324b);
            this.f37324b.clear();
            this.f37323a.writeLock().unlock();
            this.f37326d.post(new ListenerDispatcher(arrayList, this.f37325c));
        } catch (Throwable th) {
            this.f37323a.writeLock().unlock();
            throw th;
        }
    }

    /* JADX INFO: renamed from: r */
    public CharSequence m30431r(CharSequence charSequence) {
        return m30432s(charSequence, 0, charSequence == null ? 0 : charSequence.length());
    }

    /* JADX INFO: renamed from: s */
    public CharSequence m30432s(CharSequence charSequence, int i3, int i4) {
        return m30433t(charSequence, i3, i4, Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: t */
    public CharSequence m30433t(CharSequence charSequence, int i3, int i4, int i5) {
        return m30434u(charSequence, i3, i4, i5, 0);
    }

    /* JADX INFO: renamed from: u */
    public CharSequence m30434u(CharSequence charSequence, int i3, int i4, int i5, int i6) {
        boolean z2;
        Preconditions.m27673k(m30421m(), "Not initialized yet");
        Preconditions.m27668f(i3, "start cannot be negative");
        Preconditions.m27668f(i4, "end cannot be negative");
        Preconditions.m27668f(i5, "maxEmojiCount cannot be negative");
        Preconditions.m27664b(i3 <= i4, "start should be <= than end");
        if (charSequence == null) {
            return null;
        }
        Preconditions.m27664b(i3 <= charSequence.length(), "start should be < than charSequence length");
        Preconditions.m27664b(i4 <= charSequence.length(), "end should be < than charSequence length");
        if (charSequence.length() == 0 || i3 == i4) {
            return charSequence;
        }
        if (i6 != 1) {
            z2 = i6 != 2 ? this.f37330h : false;
        } else {
            z2 = true;
        }
        return this.f37327e.mo30441d(charSequence, i3, i4, i5, z2);
    }

    /* JADX INFO: renamed from: v */
    public void m30435v(InitCallback initCallback) {
        Preconditions.m27671i(initCallback, "initCallback cannot be null");
        this.f37323a.writeLock().lock();
        try {
            if (this.f37325c == 1 || this.f37325c == 2) {
                this.f37326d.post(new ListenerDispatcher(initCallback, this.f37325c));
            } else {
                this.f37324b.add(initCallback);
            }
        } finally {
            this.f37323a.writeLock().unlock();
        }
    }

    /* JADX INFO: renamed from: w */
    public void m30436w(InitCallback initCallback) {
        Preconditions.m27671i(initCallback, "initCallback cannot be null");
        this.f37323a.writeLock().lock();
        try {
            this.f37324b.remove(initCallback);
        } finally {
            this.f37323a.writeLock().unlock();
        }
    }

    /* JADX INFO: renamed from: x */
    public void m30437x(EditorInfo editorInfo) {
        if (!m30421m() || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        this.f37327e.mo30442e(editorInfo);
    }
}
