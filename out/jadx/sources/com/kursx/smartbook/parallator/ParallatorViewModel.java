package com.kursx.smartbook.parallator;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import androidx.core.net.UriKt;
import androidx.p504lifecycle.SavedStateHandle;
import androidx.p504lifecycle.ViewModel;
import androidx.p504lifecycle.ViewModelKt;
import com.google.android.gms.drive.MetadataChangeSet;
import com.google.gson.Gson;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.common.FileExtension;
import com.kursx.smartbook.common.PreferredLanguage;
import com.kursx.smartbook.common.StringUtil;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.dao.BookmarksDao;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.FileLogger;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.Splitter;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.kursx.smartbook.shared.extensions.KotlinExtensionsKt;
import com.kursx.smartbook.shared.files.Files;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p400io.FilesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H¦@¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\u00172\u0016\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u001a0\u0019j\b\u0012\u0004\u0012\u00020\u001a`\u001b¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010#\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u0017H\u0004¢\u0006\u0004\b#\u0010$J\"\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010&\u001a\u00020%2\u0006\u0010\u0013\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b(\u0010:\u001a\u0004\b;\u0010<R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u0017\u0010F\u001a\u00020A8\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\"\u0010L\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR%\u0010R\u001a\u0010\u0012\f\u0012\n N*\u0004\u0018\u00010\u00170\u00170M8\u0006¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bO\u0010QR\u001d\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00170M8\u0006¢\u0006\f\n\u0004\bS\u0010P\u001a\u0004\b=\u0010QR\u001f\u0010W\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010U0M8\u0006¢\u0006\f\n\u0004\b;\u0010P\u001a\u0004\bV\u0010QR\u001d\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00170M8\u0006¢\u0006\f\n\u0004\b#\u0010P\u001a\u0004\bX\u0010QR\"\u0010[\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010G\u001a\u0004\bB\u0010I\"\u0004\bZ\u0010KR\u0014\u0010_\u001a\u00020\\8&X¦\u0004¢\u0006\u0006\u001a\u0004\b]\u0010^¨\u0006`"}, m150671d2 = {"Lcom/kursx/smartbook/parallator/ParallatorViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/kursx/smartbook/shared/StringResource;", "stringResource", "Lcom/kursx/smartbook/shared/LanguageStorage;", "languageStorage", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/db/DatabaseHelper;", "dbHelper", "Lcom/kursx/smartbook/common/files/FilesManager;", "filesManager", "Lcom/kursx/smartbook/common/PreferredLanguage;", "preferredLanguage", "Lcom/kursx/smartbook/db/dao/BookmarksDao;", "bookmarksDao", "<init>", "(Lcom/kursx/smartbook/shared/StringResource;Lcom/kursx/smartbook/shared/LanguageStorage;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/db/DatabaseHelper;Lcom/kursx/smartbook/common/files/FilesManager;Lcom/kursx/smartbook/common/PreferredLanguage;Lcom/kursx/smartbook/db/dao/BookmarksDao;)V", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/db/table/BookEntity;", "u", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "nameId", "Ljava/util/ArrayList;", "Lcom/kursx/smartbook/parallator/ChapterItem;", "Lkotlin/collections/ArrayList;", "items", "", "x", "(Ljava/lang/String;Ljava/util/ArrayList;)V", "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "name", "o", "(Landroidx/lifecycle/SavedStateHandle;Ljava/lang/String;)Lcom/kursx/smartbook/parallator/ChapterItem;", "Ljava/io/File;", C14170v8.h.f104164b, "", "h", "(Ljava/io/File;Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "Lcom/kursx/smartbook/shared/StringResource;", "s", "()Lcom/kursx/smartbook/shared/StringResource;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/shared/LanguageStorage;", "getLanguageStorage", "()Lcom/kursx/smartbook/shared/LanguageStorage;", "f", "Lcom/kursx/smartbook/prefs/Preferences;", "getPrefs", "()Lcom/kursx/smartbook/prefs/Preferences;", "g", "Lcom/kursx/smartbook/db/DatabaseHelper;", CampaignEx.JSON_KEY_AD_K, "()Lcom/kursx/smartbook/db/DatabaseHelper;", "Lcom/kursx/smartbook/common/files/FilesManager;", C13832nb.f102296q, "()Lcom/kursx/smartbook/common/files/FilesManager;", "i", "Lcom/kursx/smartbook/db/dao/BookmarksDao;", "getBookmarksDao", "()Lcom/kursx/smartbook/db/dao/BookmarksDao;", "Lcom/kursx/smartbook/shared/FileLogger;", "j", "Lcom/kursx/smartbook/shared/FileLogger;", "getFileLogger", "()Lcom/kursx/smartbook/shared/FileLogger;", "fileLogger", "Ljava/lang/String;", TtmlNode.TAG_P, "()Ljava/lang/String;", "w", "(Ljava/lang/String;)V", "language", "Lkotlinx/coroutines/flow/MutableStateFlow;", "kotlin.jvm.PlatformType", "l", "Lkotlinx/coroutines/flow/MutableStateFlow;", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "encoding", "m", "author", "Landroid/net/Uri;", "t", "thumbnail", "r", "splitter", "v", "bookName", "Lcom/kursx/smartbook/parallator/ParallatorModel;", CampaignEx.JSON_KEY_AD_Q, "()Lcom/kursx/smartbook/parallator/ParallatorModel;", "model", "parallator_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public abstract class ParallatorViewModel extends ViewModel {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final StringResource stringResource;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final LanguageStorage languageStorage;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final DatabaseHelper dbHelper;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final FilesManager filesManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final BookmarksDao bookmarksDao;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final FileLogger fileLogger;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private String language;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final MutableStateFlow encoding;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final MutableStateFlow author;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final MutableStateFlow thumbnail;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final MutableStateFlow splitter;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private String bookName;

    public ParallatorViewModel(StringResource stringResource, LanguageStorage languageStorage, Preferences prefs, DatabaseHelper dbHelper, FilesManager filesManager, PreferredLanguage preferredLanguage, BookmarksDao bookmarksDao) {
        Intrinsics.m151744j(stringResource, "stringResource");
        Intrinsics.m151744j(languageStorage, "languageStorage");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(dbHelper, "dbHelper");
        Intrinsics.m151744j(filesManager, "filesManager");
        Intrinsics.m151744j(preferredLanguage, "preferredLanguage");
        Intrinsics.m151744j(bookmarksDao, "bookmarksDao");
        this.stringResource = stringResource;
        this.languageStorage = languageStorage;
        this.prefs = prefs;
        this.dbHelper = dbHelper;
        this.filesManager = filesManager;
        this.bookmarksDao = bookmarksDao;
        this.fileLogger = new FileLogger(ViewModelKt.m31475a(this), filesManager.getDirectoriesManager());
        this.language = (String) preferredLanguage.invoke();
        this.encoding = StateFlowKt.m159308a(Charsets.UTF_8.name());
        this.author = StateFlowKt.m159308a("Smart Book");
        this.thumbnail = StateFlowKt.m159308a(null);
        this.splitter = StateFlowKt.m159308a(Splitter.INSTANCE.m108506b(this.language));
        this.bookName = stringResource.invoke(com.kursx.smartbook.shared.R.string.f117577N0, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public static final CharSequence m104832y(File it) {
        Intrinsics.m151744j(it, "it");
        String name = it.getName();
        Intrinsics.m151743i(name, "getName(...)");
        return name;
    }

    /* JADX INFO: renamed from: h */
    public final Object m104833h(File file, Context context, Continuation continuation) {
        return BuildersKt.m158288g(Dispatchers.m158454b(), new ParallatorViewModel$copyThumbnail$2(this, context, file, null), continuation);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final MutableStateFlow getAuthor() {
        return this.author;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getBookName() {
        return this.bookName;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final DatabaseHelper getDbHelper() {
        return this.dbHelper;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final MutableStateFlow getEncoding() {
        return this.encoding;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final FilesManager getFilesManager() {
        return this.filesManager;
    }

    /* JADX INFO: renamed from: o */
    protected final ChapterItem m104839o(SavedStateHandle savedStateHandle, String name) {
        Uri uri;
        File fileM27408a;
        Intrinsics.m151744j(savedStateHandle, "savedStateHandle");
        Intrinsics.m151744j(name, "name");
        ChapterItem chapterItem = new ChapterItem(true, "", null, null, null, null, false, MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES, null);
        String str = (String) savedStateHandle.m31433f("android.intent.extra.TEXT");
        if (str != null && str.length() != 0) {
            chapterItem.m104710o(str);
            chapterItem.m104709l(name);
        } else if (Build.VERSION.SDK_INT < 23 || !Intrinsics.m151739e(savedStateHandle.m31433f("ACTION"), "android.intent.action.PROCESS_TEXT")) {
            String str2 = (String) savedStateHandle.m31433f("data");
            if (str2 != null && (uri = Uri.parse(str2)) != null && (fileM27408a = UriKt.m27408a(uri)) != null) {
                chapterItem.m104711q(fileM27408a);
                chapterItem.m104709l(fileM27408a.getName());
            }
        } else {
            chapterItem.m104710o((String) savedStateHandle.m31433f("android.intent.extra.PROCESS_TEXT"));
            chapterItem.m104709l(name);
        }
        return chapterItem;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    /* JADX INFO: renamed from: q */
    public abstract ParallatorModel mo104687q();

    /* JADX INFO: renamed from: r, reason: from getter */
    public final MutableStateFlow getSplitter() {
        return this.splitter;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final StringResource getStringResource() {
        return this.stringResource;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final MutableStateFlow getThumbnail() {
        return this.thumbnail;
    }

    /* JADX INFO: renamed from: u */
    public abstract Object mo104688u(Context context, Continuation continuation);

    /* JADX INFO: renamed from: v */
    public final void m104844v(String str) {
        Intrinsics.m151744j(str, "<set-?>");
        this.bookName = str;
    }

    /* JADX INFO: renamed from: w */
    public final void m104845w(String str) {
        Intrinsics.m151744j(str, "<set-?>");
        this.language = str;
    }

    /* JADX INFO: renamed from: x */
    public final void m104846x(String nameId, ArrayList items) {
        List listN;
        File file;
        Iterator it;
        String name;
        String strI1;
        Integer numN;
        Intrinsics.m151744j(nameId, "nameId");
        Intrinsics.m151744j(items, "items");
        FileLogger fileLogger = this.fileLogger;
        String strM87090v = new Gson().m87090v(items);
        Intrinsics.m151743i(strM87090v, "toJson(...)");
        fileLogger.m108279a("STEP_01", strM87090v);
        String str = nameId + FileExtension.TXT;
        File fileM101087b = this.filesManager.getDirectoriesManager().m101087b(nameId);
        File[] fileArrListFiles = fileM101087b.listFiles();
        if (fileArrListFiles != null) {
            listN = new ArrayList();
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    listN.add(file2);
                }
            }
        } else {
            listN = null;
        }
        if (listN == null) {
            listN = CollectionsKt.m151042n();
        }
        List listM108739k = ExtensionsKt.m108739k(listN);
        this.fileLogger.m108279a("STEP_02", CollectionsKt.m151091E0(listM108739k, ", ", null, null, 0, null, new Function1() { // from class: com.kursx.smartbook.parallator.z
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ParallatorViewModel.m104832y((File) obj);
            }
        }, 30, null));
        File file3 = (File) CollectionsKt.m151095I0(listM108739k);
        int iIntValue = (file3 == null || (name = file3.getName()) == null || (strI1 = StringsKt.m158032i1(name, "#", null, 2, null)) == null || (numN = StringsKt.m157950n(strI1)) == null) ? 0 : numN.intValue();
        Iterator it2 = items.iterator();
        int i3 = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.m151052x();
            }
            ChapterItem chapterItem = (ChapterItem) next;
            File file4 = (File) CollectionsKt.m151154x0(listM108739k, i3);
            if (file4 == null) {
                iIntValue++;
                file4 = new File(fileM101087b, iIntValue + "# " + StringUtil.f107087a.m101068k(chapterItem.getName()));
            }
            this.fileLogger.m108279a("STEP_03", file4.getName() + " " + file4.exists());
            if (file4.exists() || file4.mkdirs()) {
                FilesManager.Companion companion = FilesManager.INSTANCE;
                File file5 = new File(file4, companion.m101118a());
                File file6 = new File(file4, companion.m101119b());
                if (chapterItem.getDeleted()) {
                    this.bookmarksDao.mo101406a(str, String.valueOf(i3));
                    this.fileLogger.m108279a("STEP_04", "delete " + file4.getAbsolutePath());
                    Files.f118226a.m108811d(file4);
                } else {
                    File fileM104703f = chapterItem.m104703f();
                    file = fileM101087b;
                    it = it2;
                    this.fileLogger.m108279a("STEP_04", KotlinExtensionsKt.m108754i(fileM104703f != null ? Boolean.valueOf(fileM104703f.exists()) : null) + " " + (fileM104703f != null) + " " + file5.exists());
                    if (fileM104703f != null && fileM104703f.exists() && !Intrinsics.m151739e(fileM104703f.getAbsolutePath(), file5.getAbsolutePath())) {
                        this.fileLogger.m108279a("STEP_05", file5.delete() + " " + fileM104703f.renameTo(file5));
                    }
                    File fileM104705h = chapterItem.m104705h();
                    this.fileLogger.m108279a("STEP_06", KotlinExtensionsKt.m108754i(fileM104705h != null ? Boolean.valueOf(fileM104705h.exists()) : null) + " " + (fileM104705h != null) + " " + file6.exists());
                    if (fileM104705h != null && fileM104705h.exists() && !Intrinsics.m151739e(fileM104705h.getAbsolutePath(), file6.getAbsolutePath())) {
                        this.fileLogger.m108279a("STEP_07", file6.delete() + " " + fileM104705h.renameTo(file6));
                    }
                    String source = chapterItem.getSource();
                    if (source != null) {
                        Charset charsetForName = Charset.forName((String) this.encoding.getValue());
                        Intrinsics.m151743i(charsetForName, "forName(...)");
                        FilesKt.m151505k(file5, source, charsetForName);
                    }
                    String translation = chapterItem.getTranslation();
                    if (translation != null) {
                        Charset charsetForName2 = Charset.forName((String) this.encoding.getValue());
                        Intrinsics.m151743i(charsetForName2, "forName(...)");
                        FilesKt.m151505k(file6, translation, charsetForName2);
                    }
                }
                i3 = i4;
                fileM101087b = file;
                it2 = it;
            } else {
                this.fileLogger.m108279a("STEP_04", "else");
            }
            file = fileM101087b;
            it = it2;
            i3 = i4;
            fileM101087b = file;
            it2 = it;
        }
    }
}
