package com.kursx.smartbook.load;

import android.content.Intent;
import android.view.View;
import com.json.C14170v8;
import com.kursx.smartbook.book.text.SBSecurity;
import com.kursx.smartbook.common.FileExtension;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.load.epub.EpubDescriptionView;
import com.kursx.smartbook.load.fb2.Fb2DescriptionView;
import com.kursx.smartbook.load.p217sb.SB2DescriptionView;
import com.kursx.smartbook.load.p217sb.SBDescriptionView;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.parallator.ParallatorActivity;
import com.kursx.smartbook.server.Backends;
import com.kursx.smartbook.shared.BaseActivity;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.kursx.smartbook.shared.routing.Router;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0017\b&\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001cB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0012\u001a\u0004\b\u000e\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0017\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\n\u0010\u0013\"\u0004\b\u0016\u0010\u0015R\"\u0010\u001a\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u0015¨\u0006\u001d"}, m150671d2 = {"Lcom/kursx/smartbook/load/BookDescriptionView;", "", "Ljava/io/File;", C14170v8.h.f104164b, "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "bookLanguage", "<init>", "(Ljava/io/File;Landroid/view/View;Ljava/lang/String;)V", "a", "Ljava/io/File;", "getFile", "()Ljava/io/File;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/view/View;", "c", "()Landroid/view/View;", "Ljava/lang/String;", "()Ljava/lang/String;", "e", "(Ljava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "author", "getName", "setName", "name", "f", "Companion", "load_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public abstract class BookDescriptionView {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final File file;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final View view;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private String bookLanguage;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private String author;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private String name;

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J_\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m150671d2 = {"Lcom/kursx/smartbook/load/BookDescriptionView$Companion;", "", "<init>", "()V", "Lcom/kursx/smartbook/shared/routing/Router;", "router", "Lcom/kursx/smartbook/db/DatabaseHelper;", "dbHelper", "Lcom/kursx/smartbook/shared/BaseActivity;", "activity", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "remoteConfig", "", "bookLanguage", "Lcom/kursx/smartbook/common/files/FilesManager;", "filesManager", "Lcom/kursx/smartbook/shared/LanguageStorage;", "languageStorage", "Lcom/kursx/smartbook/load/DefaultBooks;", "defaultBooks", "Lcom/kursx/smartbook/server/Backends;", "backends", "Lcom/kursx/smartbook/load/BookDescriptionView;", "a", "(Lcom/kursx/smartbook/shared/routing/Router;Lcom/kursx/smartbook/db/DatabaseHelper;Lcom/kursx/smartbook/shared/BaseActivity;Lcom/kursx/smartbook/db/table/BookEntity;Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;Ljava/lang/String;Lcom/kursx/smartbook/common/files/FilesManager;Lcom/kursx/smartbook/shared/LanguageStorage;Lcom/kursx/smartbook/load/DefaultBooks;Lcom/kursx/smartbook/server/Backends;)Lcom/kursx/smartbook/load/BookDescriptionView;", "load_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final BookDescriptionView m103932a(Router router, DatabaseHelper dbHelper, BaseActivity activity, BookEntity bookEntity, FirebaseRemoteConfig remoteConfig, String bookLanguage, FilesManager filesManager, LanguageStorage languageStorage, DefaultBooks defaultBooks, Backends backends) {
            BookDescriptionView sB2DescriptionView;
            BookDescriptionView epubDescriptionView;
            Intrinsics.m151744j(router, "router");
            Intrinsics.m151744j(dbHelper, "dbHelper");
            Intrinsics.m151744j(activity, "activity");
            Intrinsics.m151744j(bookEntity, "bookEntity");
            Intrinsics.m151744j(remoteConfig, "remoteConfig");
            Intrinsics.m151744j(bookLanguage, "bookLanguage");
            Intrinsics.m151744j(filesManager, "filesManager");
            Intrinsics.m151744j(languageStorage, "languageStorage");
            Intrinsics.m151744j(defaultBooks, "defaultBooks");
            Intrinsics.m151744j(backends, "backends");
            if (StringExtensionsKt.m108763b(bookEntity.getFilename(), FileExtension.FB2)) {
                View viewInflate = View.inflate(activity, R.layout.f111093b, null);
                Intrinsics.m151743i(viewInflate, "inflate(...)");
                epubDescriptionView = new Fb2DescriptionView(router, dbHelper, activity, viewInflate, filesManager.m101111f(bookEntity.getFilename()), bookEntity, bookLanguage, languageStorage, defaultBooks);
            } else {
                if (!StringExtensionsKt.m108763b(bookEntity.getFilename(), FileExtension.EPUB)) {
                    if (StringExtensionsKt.m108763b(bookEntity.getFilename(), FileExtension.SB)) {
                        File fileM101111f = filesManager.m101111f(bookEntity.getFilename());
                        View viewInflate2 = View.inflate(activity, R.layout.f111094c, null);
                        Intrinsics.m151743i(viewInflate2, "inflate(...)");
                        sB2DescriptionView = new SBDescriptionView(viewInflate2, fileM101111f, SBSecurity.f106033a.m100354e(fileM101111f), remoteConfig, filesManager, bookLanguage, backends);
                    } else {
                        if (!StringExtensionsKt.m108763b(bookEntity.getFilename(), FileExtension.SB2)) {
                            if (!StringExtensionsKt.m108763b(bookEntity.getFilename(), FileExtension.TXT)) {
                                throw new IllegalArgumentException();
                            }
                            Intent intentPutExtra = new Intent(activity, (Class<?>) ParallatorActivity.class).putExtra("BOOK_ID", bookEntity.getId());
                            Intrinsics.m151743i(intentPutExtra, "putExtra(...)");
                            Router.DefaultImpls.m108937f(router, intentPutExtra, false, 2, null);
                            return null;
                        }
                        File fileM101111f2 = filesManager.m101111f(bookEntity.getFilename());
                        View viewInflate3 = View.inflate(activity, R.layout.f111094c, null);
                        Intrinsics.m151743i(viewInflate3, "inflate(...)");
                        sB2DescriptionView = new SB2DescriptionView(viewInflate3, fileM101111f2, SBSecurity.f106033a.m100353d(fileM101111f2), remoteConfig, filesManager, bookLanguage, backends);
                    }
                    return sB2DescriptionView;
                }
                View viewInflate4 = View.inflate(activity, R.layout.f111093b, null);
                Intrinsics.m151743i(viewInflate4, "inflate(...)");
                epubDescriptionView = new EpubDescriptionView(dbHelper, activity, viewInflate4, filesManager.m101111f(bookEntity.getFilename()), bookEntity, bookLanguage, router, languageStorage, defaultBooks);
            }
            return epubDescriptionView;
        }
    }

    public BookDescriptionView(File file, View view, String bookLanguage) {
        Intrinsics.m151744j(file, "file");
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(bookLanguage, "bookLanguage");
        this.file = file;
        this.view = view;
        this.bookLanguage = bookLanguage;
        this.author = "";
        this.name = "";
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAuthor() {
        return this.author;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getBookLanguage() {
        return this.bookLanguage;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final View getView() {
        return this.view;
    }

    /* JADX INFO: renamed from: d */
    public final void m103930d(String str) {
        Intrinsics.m151744j(str, "<set-?>");
        this.author = str;
    }

    /* JADX INFO: renamed from: e */
    public final void m103931e(String str) {
        Intrinsics.m151744j(str, "<set-?>");
        this.bookLanguage = str;
    }
}
