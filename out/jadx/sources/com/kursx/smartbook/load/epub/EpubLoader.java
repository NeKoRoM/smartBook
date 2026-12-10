package com.kursx.smartbook.load.epub;

import android.content.Context;
import android.view.View;
import com.json.C14170v8;
import com.kursx.smartbook.book.text.EpubBookTextProvider;
import com.kursx.smartbook.common.FileExtension;
import com.kursx.smartbook.common.StringUtil;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.load.BookLoadedInformer;
import com.kursx.smartbook.load.BookLoader;
import com.kursx.smartbook.load.DefaultBooks;
import com.kursx.smartbook.load.LoadActivity;
import com.kursx.smartbook.load.R;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.repository.BooksRepository;
import com.kursx.smartbook.p211db.repository.DividingRepository;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.p211db.table.LangEntity;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.files.Files;
import com.kursx.smartbook.shared.model.BookConfig;
import com.kursx.smartbook.shared.model.ChapterConfig;
import com.kursx.smartbook.shared.mvp.MvpView;
import com.kursx.smartbook.shared.routing.Router;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nl.siegmann.epublib.domain.EpubBook;
import nl.siegmann.epublib.domain.Resource;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\u0018\u0000 \u001e2\u00020\u0001:\u00018BA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011JA\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J/\u0010*\u001a\u00020)2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010,R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010-R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107¨\u00069"}, m150671d2 = {"Lcom/kursx/smartbook/load/epub/EpubLoader;", "Lcom/kursx/smartbook/load/BookLoader;", "Lcom/kursx/smartbook/shared/routing/Router;", "router", "Lcom/kursx/smartbook/common/files/FilesManager;", "filesManager", "Lcom/kursx/smartbook/db/repository/BooksRepository;", "booksRepository", "Lcom/kursx/smartbook/load/BookLoadedInformer;", "informBookLoaded", "Lcom/kursx/smartbook/shared/LanguageStorage;", "languageStorage", "Lcom/kursx/smartbook/load/DefaultBooks;", "defaultBooks", "Lcom/kursx/smartbook/db/repository/DividingRepository;", "dividingRepository", "<init>", "(Lcom/kursx/smartbook/shared/routing/Router;Lcom/kursx/smartbook/common/files/FilesManager;Lcom/kursx/smartbook/db/repository/BooksRepository;Lcom/kursx/smartbook/load/BookLoadedInformer;Lcom/kursx/smartbook/shared/LanguageStorage;Lcom/kursx/smartbook/load/DefaultBooks;Lcom/kursx/smartbook/db/repository/DividingRepository;)V", "Landroid/content/Context;", "context", "Lnl/siegmann/epublib/domain/EpubBook;", "epub", "Ljava/io/File;", C14170v8.h.f104164b, "Lcom/kursx/smartbook/load/epub/EpubDescriptionView;", "epubDescriptionView", "Lcom/kursx/smartbook/db/DatabaseHelper;", "dbHelper", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "h", "(Landroid/content/Context;Lnl/siegmann/epublib/domain/EpubBook;Ljava/io/File;Lcom/kursx/smartbook/load/epub/EpubDescriptionView;Lcom/kursx/smartbook/db/DatabaseHelper;Lcom/kursx/smartbook/db/table/BookEntity;)Lcom/kursx/smartbook/db/table/BookEntity;", "", "a", "()I", "Lcom/kursx/smartbook/load/LoadActivity;", "activity", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "language", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/io/File;Lcom/kursx/smartbook/load/LoadActivity;Landroid/view/View;Ljava/lang/String;)V", "Lcom/kursx/smartbook/shared/routing/Router;", "Lcom/kursx/smartbook/common/files/FilesManager;", "c", "Lcom/kursx/smartbook/db/repository/BooksRepository;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/load/BookLoadedInformer;", "e", "Lcom/kursx/smartbook/shared/LanguageStorage;", "f", "Lcom/kursx/smartbook/load/DefaultBooks;", "g", "Lcom/kursx/smartbook/db/repository/DividingRepository;", "Companion", "load_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class EpubLoader extends BookLoader {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Router router;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final FilesManager filesManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final BooksRepository booksRepository;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final BookLoadedInformer informBookLoaded;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final LanguageStorage languageStorage;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final DefaultBooks defaultBooks;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final DividingRepository dividingRepository;

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"Lcom/kursx/smartbook/load/epub/EpubLoader$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lnl/siegmann/epublib/domain/EpubBook;", "epub", "", "version", "", "Lcom/kursx/smartbook/shared/model/ChapterConfig;", "c", "(Landroid/content/Context;Lnl/siegmann/epublib/domain/EpubBook;I)Ljava/util/List;", "EPUB_VERSION", "I", "load_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static final ChapterConfig m104032d(String name, List list, ArrayList sections) {
            Intrinsics.m151744j(name, "name");
            Intrinsics.m151744j(list, "<unused var>");
            Intrinsics.m151744j(sections, "sections");
            if (sections.size() <= 0) {
                return new ChapterConfig(name, 0, 0, null, null, 30, null);
            }
            ChapterConfig chapterConfig = new ChapterConfig(null, 0, 0, null, null, 31, null);
            chapterConfig.m108850j(name);
            chapterConfig.m108852l(sections);
            return chapterConfig;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public static final ChapterConfig m104033e(String name, List list) {
            Intrinsics.m151744j(name, "name");
            Intrinsics.m151744j(list, "<unused var>");
            return new ChapterConfig(name, 0, 0, null, null, 30, null);
        }

        /* JADX INFO: renamed from: c */
        public final List m104034c(Context context, EpubBook epub, int version) {
            Intrinsics.m151744j(context, "context");
            Intrinsics.m151744j(epub, "epub");
            return EpubBookTextProvider.INSTANCE.m100325k(context, version, epub, new Function3() { // from class: com.kursx.smartbook.load.epub.d
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return EpubLoader.Companion.m104032d((String) obj, (List) obj2, (ArrayList) obj3);
                }
            }, new Function2() { // from class: com.kursx.smartbook.load.epub.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EpubLoader.Companion.m104033e((String) obj, (List) obj2);
                }
            });
        }
    }

    public EpubLoader(Router router, FilesManager filesManager, BooksRepository booksRepository, BookLoadedInformer informBookLoaded, LanguageStorage languageStorage, DefaultBooks defaultBooks, DividingRepository dividingRepository) {
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(filesManager, "filesManager");
        Intrinsics.m151744j(booksRepository, "booksRepository");
        Intrinsics.m151744j(informBookLoaded, "informBookLoaded");
        Intrinsics.m151744j(languageStorage, "languageStorage");
        Intrinsics.m151744j(defaultBooks, "defaultBooks");
        Intrinsics.m151744j(dividingRepository, "dividingRepository");
        this.router = router;
        this.filesManager = filesManager;
        this.booksRepository = booksRepository;
        this.informBookLoaded = informBookLoaded;
        this.languageStorage = languageStorage;
        this.defaultBooks = defaultBooks;
        this.dividingRepository = dividingRepository;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m104027f(View view, View view2, final LoadActivity loadActivity, final EpubLoader epubLoader, EpubBook epubBook, File file, EpubDescriptionView epubDescriptionView, View view3) {
        ViewExtensionsKt.m108796q(view);
        ViewExtensionsKt.m108797r(ViewExtensionsKt.m108791l(view2, R.id.f111086l));
        MvpView.DefaultImpls.m108891d(loadActivity, new EpubLoader$initView$1$1$1(epubLoader, loadActivity, epubBook, file, epubDescriptionView, null), new Function1() { // from class: com.kursx.smartbook.load.epub.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EpubLoader.m104028g(this.f111136b, loadActivity, (BookEntity) obj);
            }
        }, false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final Unit m104028g(EpubLoader epubLoader, LoadActivity loadActivity, BookEntity book) {
        Intrinsics.m151744j(book, "book");
        Router router = epubLoader.router;
        String filename = book.getFilename();
        boolean booleanExtra = loadActivity.getIntent().getBooleanExtra("READER", false);
        List integerArrayListExtra = loadActivity.getIntent().getIntegerArrayListExtra("CHAPTERS_PATH");
        if (integerArrayListExtra == null) {
            integerArrayListExtra = CollectionsKt.m151042n();
        }
        Router.DefaultImpls.m108932a(router, filename, true, booleanExtra, integerArrayListExtra, null, 16, null);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public final BookEntity m104029h(Context context, EpubBook epub, File file, EpubDescriptionView epubDescriptionView, DatabaseHelper dbHelper, BookEntity bookEntity) {
        String string = epubDescriptionView.getTitleEditText().getText().toString();
        String strM101068k = StringUtil.f107087a.m101068k(string);
        if (strM101068k.length() == 0) {
            strM101068k = String.valueOf(new Date().getTime());
        }
        String str = ((Object) strM101068k) + FileExtension.EPUB.getValue();
        BookEntity bookEntityMo101436b = bookEntity == null ? dbHelper.getBooksDao().mo101436b(str) : bookEntity;
        if (bookEntityMo101436b == null) {
            bookEntityMo101436b = this.booksRepository.m101566a(epubDescriptionView.getBookLanguage(), string, epubDescriptionView.getAuthor(), str, new BookConfig(INSTANCE.m104034c(context, epub, 3)), (64 & 32) != 0 ? null : null, (64 & 64) != 0 ? null : Float.valueOf(3.0f), (64 & 128) != 0 ? "(\n\n|\r\n\r\n)" : null);
            BookLoadedInformer bookLoadedInformer = this.informBookLoaded;
            String strM161749i = epub.m161749i();
            Intrinsics.m151743i(strM161749i, "getTitle(...)");
            bookLoadedInformer.invoke(strM161749i);
        } else {
            bookEntityMo101436b.m101680M(new BookConfig(INSTANCE.m104034c(context, epub, (int) bookEntityMo101436b.m101698c())));
            this.filesManager.getDirectoriesManager().m101101t(bookEntityMo101436b.m101713r()).delete();
            dbHelper.getBooksDao().mo101438d(bookEntityMo101436b);
            this.dividingRepository.m101571b(bookEntityMo101436b);
        }
        Resource resourceM161742a = epub.m161742a();
        if (resourceM161742a != null) {
            Files files = Files.f118226a;
            byte[] bArrMo161769a = resourceM161742a.mo161769a();
            Intrinsics.m151743i(bArrMo161769a, "getData(...)");
            files.m108808a(bArrMo161769a, this.filesManager.m101115k(bookEntityMo101436b.m101719x()));
        }
        Files.f118226a.m108810c(file, this.filesManager.m101111f(bookEntityMo101436b.getFilename()));
        dbHelper.getBooksDao().mo101446l(bookEntityMo101436b);
        Iterator it = bookEntityMo101436b.getLangs().iterator();
        while (it.hasNext()) {
            ((LangEntity) it.next()).m101777d(null);
        }
        return bookEntityMo101436b;
    }

    @Override // com.kursx.smartbook.load.BookLoader
    /* JADX INFO: renamed from: a */
    public int mo103938a() {
        return R.layout.f111093b;
    }

    @Override // com.kursx.smartbook.load.BookLoader
    /* JADX INFO: renamed from: b */
    public void mo103939b(final File file, final LoadActivity activity, View view, String language) {
        Intrinsics.m151744j(file, "file");
        Intrinsics.m151744j(activity, "activity");
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(language, "language");
        final EpubDescriptionView epubDescriptionView = new EpubDescriptionView(activity.m103976J0(), activity, view, file, null, language, this.router, this.languageStorage, this.defaultBooks);
        final View viewM103929c = epubDescriptionView.getView();
        final View viewM108791l = ViewExtensionsKt.m108791l(viewM103929c, R.id.f111085k);
        final EpubBook epubBookM104022i = epubDescriptionView.getEpub();
        if (epubBookM104022i != null) {
            ViewExtensionsKt.m108797r(viewM108791l);
            viewM108791l.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.load.epub.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    EpubLoader.m104027f(viewM108791l, viewM103929c, activity, this, epubBookM104022i, file, epubDescriptionView, view2);
                }
            });
        }
    }
}
