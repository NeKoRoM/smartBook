package com.kursx.smartbook.common.files;

import android.content.Context;
import com.json.C12918ad;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b)\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\fJ\u001f\u0010\u000f\u001a\n \u000e*\u0004\u0018\u00010\n0\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\fJ\u001d\u0010\u0016\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\fJ\u001d\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\b¢\u0006\u0004\b\u001d\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010 R\u0017\u0010#\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0016\u0010!\u001a\u0004\b\"\u0010\u0012R\u001b\u0010&\u001a\u00020\n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010$\u001a\u0004\b%\u0010\u0012R\u0017\u0010(\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0011\u0010!\u001a\u0004\b'\u0010\u0012R\u0017\u0010*\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000f\u0010!\u001a\u0004\b)\u0010\u0012R\u0017\u0010,\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\r\u0010!\u001a\u0004\b+\u0010\u0012R\u0017\u0010.\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0018\u0010!\u001a\u0004\b-\u0010\u0012R\u0011\u00100\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b/\u0010\u0012R\u0011\u00102\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b1\u0010\u0012¨\u00063"}, m150671d2 = {"Lcom/kursx/smartbook/common/files/DirectoriesManager;", "", "", "saveToSD", "Landroid/content/Context;", "context", "<init>", "(ZLandroid/content/Context;)V", "", "name", "Ljava/io/File;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;)Ljava/io/File;", "g", "kotlin.jvm.PlatformType", "f", "(Landroid/content/Context;)Ljava/io/File;", "e", "()Ljava/io/File;", "r", "t", "dir", "c", "(Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;", "h", C12918ad.f95477p, C13832nb.f102296q, "(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;", "nameId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "a", "Z", "Landroid/content/Context;", "Ljava/io/File;", CampaignEx.JSON_KEY_AD_K, "filesDir", "Lkotlin/Lazy;", "m", "prefsDir", "i", "booksDirectory", "l", "fontsDir", TtmlNode.TAG_P, "videosDir", CampaignEx.JSON_KEY_AD_Q, "wordsDir", "j", "cacheDir", "o", "thumbnailsDir", "common_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class DirectoriesManager {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final boolean saveToSD;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final File filesDir;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Lazy prefsDir;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final File booksDirectory;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final File fontsDir;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final File videosDir;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final File wordsDir;

    public DirectoriesManager(boolean z2, Context context) {
        Intrinsics.m151744j(context, "context");
        this.saveToSD = z2;
        this.context = context;
        File filesDir = context.getFilesDir();
        Intrinsics.m151743i(filesDir, "getFilesDir(...)");
        this.filesDir = filesDir;
        this.prefsDir = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.common.files.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DirectoriesManager.m101086s(this.f107120b);
            }
        });
        this.booksDirectory = z2 ? m101089e() : m101100r();
        this.fontsDir = m101085g("fonts");
        File externalFilesDir = context.getExternalFilesDir("videos");
        this.videosDir = externalFilesDir == null ? m101083d("videos") : externalFilesDir;
        this.wordsDir = m101083d("words");
    }

    /* JADX INFO: renamed from: d */
    private final File m101083d(String name) {
        File file = new File(m101092j(), name);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* JADX INFO: renamed from: f */
    private final File m101084f(Context context) {
        File externalFilesDir = context.getExternalFilesDir(null);
        return externalFilesDir == null ? context.getFilesDir() : externalFilesDir;
    }

    /* JADX INFO: renamed from: g */
    private final File m101085g(String name) {
        File file = new File(this.context.getFilesDir(), name);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static final File m101086s(DirectoriesManager directoriesManager) {
        return new File(directoriesManager.context.getFilesDir().getParentFile(), "shared_prefs");
    }

    /* JADX INFO: renamed from: b */
    public final File m101087b(String nameId) {
        Intrinsics.m151744j(nameId, "nameId");
        File file = new File(this.booksDirectory, nameId);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* JADX INFO: renamed from: c */
    public final File m101088c(String name, String dir) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(dir, "dir");
        File file = new File(new File(this.booksDirectory, name), dir);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* JADX INFO: renamed from: e */
    public final File m101089e() {
        File externalFilesDir = this.context.getExternalFilesDir("/books/");
        return externalFilesDir == null ? new File(this.context.getFilesDir(), "books") : externalFilesDir;
    }

    /* JADX INFO: renamed from: h */
    public final File m101090h(String name) {
        Intrinsics.m151744j(name, "name");
        File file = new File(this.booksDirectory, name);
        if (file.isDirectory() && !file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final File getBooksDirectory() {
        return this.booksDirectory;
    }

    /* JADX INFO: renamed from: j */
    public final File m101092j() {
        File externalCacheDir = this.context.getExternalCacheDir();
        if (externalCacheDir != null) {
            if (!externalCacheDir.exists() && !externalCacheDir.mkdirs()) {
                externalCacheDir = null;
            }
            if (externalCacheDir != null) {
                return externalCacheDir;
            }
        }
        File cacheDir = this.context.getCacheDir();
        Intrinsics.m151743i(cacheDir, "getCacheDir(...)");
        return cacheDir;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final File getFilesDir() {
        return this.filesDir;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final File getFontsDir() {
        return this.fontsDir;
    }

    /* JADX INFO: renamed from: m */
    public final File m101095m() {
        return (File) this.prefsDir.getValue();
    }

    /* JADX INFO: renamed from: n */
    public final File m101096n(Context context, String lang) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(lang, "lang");
        File file = new File(m101084f(context) + "/sbt/", lang);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* JADX INFO: renamed from: o */
    public final File m101097o() {
        if (this.saveToSD) {
            File externalFilesDir = this.context.getExternalFilesDir("/thumbnails/");
            return externalFilesDir == null ? new File(this.context.getFilesDir(), "thumbnails") : externalFilesDir;
        }
        File file = new File(this.context.getFilesDir(), "thumbnails/");
        if (file.exists()) {
            return file;
        }
        file.mkdir();
        return file;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final File getVideosDir() {
        return this.videosDir;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final File getWordsDir() {
        return this.wordsDir;
    }

    /* JADX INFO: renamed from: r */
    public final File m101100r() {
        File filesDir = this.context.getFilesDir();
        Intrinsics.m151743i(filesDir, "getFilesDir(...)");
        return filesDir;
    }

    /* JADX INFO: renamed from: t */
    public final File m101101t(String name) {
        Intrinsics.m151744j(name, "name");
        if (!this.wordsDir.exists()) {
            this.wordsDir.mkdirs();
        }
        return new File(this.wordsDir, name + ".json");
    }
}
