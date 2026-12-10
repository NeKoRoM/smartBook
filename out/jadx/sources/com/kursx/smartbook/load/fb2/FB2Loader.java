package com.kursx.smartbook.load.fb2;

import android.content.Context;
import android.util.Base64;
import android.view.View;
import com.json.C14170v8;
import com.kursx.fb2.Binary;
import com.kursx.fb2.Epigraph;
import com.kursx.fb2.FictionBook;
import com.kursx.fb2.Image;
import com.kursx.fb2.Section;
import com.kursx.fb2.Tag;
import com.kursx.fb2.Title;
import com.kursx.smartbook.common.FileExtension;
import com.kursx.smartbook.common.StringUtil;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.load.BookLoadedInformer;
import com.kursx.smartbook.load.BookLoader;
import com.kursx.smartbook.load.DefaultBooks;
import com.kursx.smartbook.load.LoadActivity;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.repository.BooksRepository;
import com.kursx.smartbook.p211db.repository.DividingRepository;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.p211db.table.LangEntity;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.R;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\u0018\u0000 \u001e2\u00020\u0001:\u00018BA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011JA\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J/\u0010*\u001a\u00020)2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010,R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010-R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107¨\u00069"}, m150671d2 = {"Lcom/kursx/smartbook/load/fb2/FB2Loader;", "Lcom/kursx/smartbook/load/BookLoader;", "Lcom/kursx/smartbook/shared/routing/Router;", "router", "Lcom/kursx/smartbook/common/files/FilesManager;", "filesManager", "Lcom/kursx/smartbook/db/repository/BooksRepository;", "booksRepository", "Lcom/kursx/smartbook/load/BookLoadedInformer;", "informBookLoaded", "Lcom/kursx/smartbook/shared/LanguageStorage;", "languageStorage", "Lcom/kursx/smartbook/load/DefaultBooks;", "defaultBooks", "Lcom/kursx/smartbook/db/repository/DividingRepository;", "dividingRepository", "<init>", "(Lcom/kursx/smartbook/shared/routing/Router;Lcom/kursx/smartbook/common/files/FilesManager;Lcom/kursx/smartbook/db/repository/BooksRepository;Lcom/kursx/smartbook/load/BookLoadedInformer;Lcom/kursx/smartbook/shared/LanguageStorage;Lcom/kursx/smartbook/load/DefaultBooks;Lcom/kursx/smartbook/db/repository/DividingRepository;)V", "Landroid/content/Context;", "context", "Lcom/kursx/fb2/FictionBook;", "fb2", "Ljava/io/File;", C14170v8.h.f104164b, "Lcom/kursx/smartbook/load/fb2/Fb2DescriptionView;", "fb2DescriptionView", "Lcom/kursx/smartbook/db/DatabaseHelper;", "dbHelper", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "h", "(Landroid/content/Context;Lcom/kursx/fb2/FictionBook;Ljava/io/File;Lcom/kursx/smartbook/load/fb2/Fb2DescriptionView;Lcom/kursx/smartbook/db/DatabaseHelper;Lcom/kursx/smartbook/db/table/BookEntity;)Lcom/kursx/smartbook/db/table/BookEntity;", "", "a", "()I", "Lcom/kursx/smartbook/load/LoadActivity;", "activity", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "language", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/io/File;Lcom/kursx/smartbook/load/LoadActivity;Landroid/view/View;Ljava/lang/String;)V", "Lcom/kursx/smartbook/shared/routing/Router;", "Lcom/kursx/smartbook/common/files/FilesManager;", "c", "Lcom/kursx/smartbook/db/repository/BooksRepository;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/load/BookLoadedInformer;", "e", "Lcom/kursx/smartbook/shared/LanguageStorage;", "f", "Lcom/kursx/smartbook/load/DefaultBooks;", "g", "Lcom/kursx/smartbook/db/repository/DividingRepository;", "Companion", "load_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FB2Loader extends BookLoader {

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
    @Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u00020\u0010*\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m150671d2 = {"Lcom/kursx/smartbook/load/fb2/FB2Loader$Companion;", "", "<init>", "()V", "Lcom/kursx/fb2/FictionBook;", "fb2", "Landroid/content/Context;", "context", "", "Lcom/kursx/smartbook/shared/model/ChapterConfig;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/kursx/fb2/FictionBook;Landroid/content/Context;)Ljava/util/List;", "Lcom/kursx/fb2/Section;", "section", "a", "(Lcom/kursx/fb2/Section;)Lcom/kursx/smartbook/shared/model/ChapterConfig;", "", "c", "(Lcom/kursx/smartbook/shared/model/ChapterConfig;Lcom/kursx/fb2/Section;)V", "load_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final ChapterConfig m104044a(Section section) {
            Intrinsics.m151744j(section, "section");
            ChapterConfig chapterConfig = new ChapterConfig(null, 0, 0, null, null, 31, null);
            chapterConfig.m108852l(new ArrayList());
            m104046c(chapterConfig, section);
            List<Section> listM99313h = section.m99313h();
            Intrinsics.m151743i(listM99313h, "getSections(...)");
            for (Section section2 : listM99313h) {
                Companion companion = FB2Loader.INSTANCE;
                Intrinsics.m151741g(section2);
                ChapterConfig chapterConfigM104044a = companion.m104044a(section2);
                ArrayList chapters = chapterConfig.getChapters();
                Intrinsics.m151741g(chapters);
                chapters.add(chapterConfigM104044a);
            }
            return chapterConfig;
        }

        /* JADX INFO: renamed from: b */
        public final List m104045b(FictionBook fb2, Context context) {
            Intrinsics.m151744j(fb2, "fb2");
            Intrinsics.m151744j(context, "context");
            ArrayList<Section> arrayList = new ArrayList(fb2.m99291c().m99281a());
            if (fb2.m99292e().m99285c().m99321a() != null) {
                Section section = new Section();
                section.m99316l(fb2.m99292e().m99285c().m99321a());
                section.m99318n(new Title(context.getString(R.string.f117778j)));
                Unit unit = Unit.f175455a;
                arrayList.add(0, section);
            }
            ArrayList arrayList2 = new ArrayList();
            for (Section section2 : arrayList) {
                Companion companion = FB2Loader.INSTANCE;
                Intrinsics.m151741g(section2);
                arrayList2.add(companion.m104044a(section2));
            }
            return arrayList2;
        }

        /* JADX INFO: renamed from: c */
        public final void m104046c(ChapterConfig chapterConfig, Section section) {
            Intrinsics.m151744j(chapterConfig, "<this>");
            Intrinsics.m151744j(section, "section");
            List listM99312g = section.m99312g();
            Intrinsics.m151743i(listM99312g, "getEpigraphs(...)");
            if (listM99312g.isEmpty()) {
                String strM99314i = section.m99314i(". ", "\n");
                Intrinsics.m151743i(strM99314i, "getTitleString(...)");
                ArrayList arrayList = new ArrayList(new Regex("\n").m157915n(strM99314i, 0));
                if (!arrayList.isEmpty()) {
                    Object obj = arrayList.get(0);
                    Intrinsics.m151743i(obj, "get(...)");
                    chapterConfig.m108850j((String) obj);
                }
                arrayList.remove(0);
                if (arrayList.isEmpty()) {
                    return;
                }
                chapterConfig.m108849i(StringUtil.f107087a.m101060c(arrayList, "\n"));
                return;
            }
            String strM99314i2 = section.m99314i(". ", "\n");
            Intrinsics.m151743i(strM99314i2, "getTitleString(...)");
            chapterConfig.m108850j(strM99314i2);
            ArrayList arrayList2 = new ArrayList();
            Iterator it = listM99312g.iterator();
            while (it.hasNext()) {
                Iterator it2 = ((Epigraph) it.next()).m99286c().iterator();
                Intrinsics.m151743i(it2, "iterator(...)");
                while (it2.hasNext()) {
                    String strMo99277a = ((Tag) it2.next()).mo99277a();
                    if (strMo99277a == null) {
                        strMo99277a = "";
                    }
                    arrayList2.add(strMo99277a);
                }
            }
            chapterConfig.m108849i(StringUtil.f107087a.m101060c(arrayList2, "\n"));
        }
    }

    public FB2Loader(Router router, FilesManager filesManager, BooksRepository booksRepository, BookLoadedInformer informBookLoaded, LanguageStorage languageStorage, DefaultBooks defaultBooks, DividingRepository dividingRepository) {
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
    public static final void m104041f(View view, View view2, final LoadActivity loadActivity, final FB2Loader fB2Loader, FictionBook fictionBook, File file, Fb2DescriptionView fb2DescriptionView, View view3) {
        ViewExtensionsKt.m108796q(view);
        ViewExtensionsKt.m108797r(ViewExtensionsKt.m108791l(view2, com.kursx.smartbook.load.R.id.f111086l));
        MvpView.DefaultImpls.m108891d(loadActivity, new FB2Loader$initView$1$1$1(fB2Loader, loadActivity, fictionBook, file, fb2DescriptionView, null), new Function1() { // from class: com.kursx.smartbook.load.fb2.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FB2Loader.m104042g(this.f111180b, loadActivity, (BookEntity) obj);
            }
        }, false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final Unit m104042g(FB2Loader fB2Loader, LoadActivity loadActivity, BookEntity book) {
        Intrinsics.m151744j(book, "book");
        Router router = fB2Loader.router;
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
    public final BookEntity m104043h(Context context, FictionBook fb2, File file, Fb2DescriptionView fb2DescriptionView, DatabaseHelper dbHelper, BookEntity bookEntity) {
        String strJ;
        String string = fb2DescriptionView.getTitleEditText().getText().toString();
        String strM101068k = StringUtil.f107087a.m101068k(string);
        if (strM101068k.length() == 0) {
            strM101068k = String.valueOf(new Date().getTime());
        }
        String str = ((Object) strM101068k) + FileExtension.FB2.getValue();
        BookEntity bookEntityMo101436b = bookEntity == null ? dbHelper.getBooksDao().mo101436b(str) : bookEntity;
        List listM104045b = INSTANCE.m104045b(fb2, context);
        if (bookEntityMo101436b == null) {
            bookEntityMo101436b = this.booksRepository.m101566a(fb2DescriptionView.getBookLanguage(), string, fb2DescriptionView.getAuthor(), str, new BookConfig(listM104045b), (64 & 32) != 0 ? null : null, (64 & 64) != 0 ? null : null, (64 & 128) != 0 ? "(\n\n|\r\n\r\n)" : null);
            String strM99295h = fb2.m99295h();
            if (strM99295h != null) {
                this.informBookLoaded.invoke(strM99295h);
            }
        } else {
            bookEntityMo101436b.m101680M(new BookConfig(listM104045b));
            this.filesManager.getDirectoriesManager().m101101t(bookEntityMo101436b.m101713r()).delete();
            dbHelper.getBooksDao().mo101438d(bookEntityMo101436b);
            this.dividingRepository.m101571b(bookEntityMo101436b);
        }
        BookEntity bookEntity2 = bookEntityMo101436b;
        ArrayList arrayListM99324d = fb2.m99292e().m99285c().m99324d();
        Intrinsics.m151741g(arrayListM99324d);
        if (!arrayListM99324d.isEmpty()) {
            String strM99298b = ((Image) arrayListM99324d.get(0)).m99298b();
            if (strM99298b == null || (strJ = StringsKt.m157963J(strM99298b, "#", "", false, 4, null)) == null) {
                strJ = "";
            }
            Binary binary = (Binary) fb2.m99290b().get(strJ);
            if (binary != null) {
                try {
                    Files files = Files.f118226a;
                    byte[] bArrDecode = Base64.decode(binary.m99280c(), 0);
                    Intrinsics.m151743i(bArrDecode, "decode(...)");
                    files.m108808a(bArrDecode, this.filesManager.m101115k(bookEntity2.m101719x()));
                } catch (IllegalArgumentException e3) {
                    if (Intrinsics.m151739e(e3.getMessage(), "bad base-64")) {
                        e3.printStackTrace();
                    } else {
                        LoggerKt.m108356c(e3, null, 2, null);
                    }
                }
            }
        }
        Files.f118226a.m108810c(file, this.filesManager.m101111f(bookEntity2.getFilename()));
        dbHelper.getBooksDao().mo101446l(bookEntity2);
        Iterator it = bookEntity2.getLangs().iterator();
        while (it.hasNext()) {
            ((LangEntity) it.next()).m101777d(null);
        }
        Files.f118226a.m108811d(new File(this.filesManager.getDirectoriesManager().getBooksDirectory(), "fb2_temp"));
        return bookEntity2;
    }

    @Override // com.kursx.smartbook.load.BookLoader
    /* JADX INFO: renamed from: a */
    public int mo103938a() {
        return com.kursx.smartbook.load.R.layout.f111093b;
    }

    @Override // com.kursx.smartbook.load.BookLoader
    /* JADX INFO: renamed from: b */
    public void mo103939b(final File file, final LoadActivity activity, View view, String language) {
        Intrinsics.m151744j(file, "file");
        Intrinsics.m151744j(activity, "activity");
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(language, "language");
        final Fb2DescriptionView fb2DescriptionView = new Fb2DescriptionView(this.router, activity.m103976J0(), activity, view, file, null, language, this.languageStorage, this.defaultBooks);
        final View viewM103929c = fb2DescriptionView.getView();
        final View viewM108791l = ViewExtensionsKt.m108791l(viewM103929c, com.kursx.smartbook.load.R.id.f111085k);
        final FictionBook fictionBookM104056k = fb2DescriptionView.getFb2();
        if (fictionBookM104056k != null) {
            ViewExtensionsKt.m108797r(viewM108791l);
            viewM108791l.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.load.fb2.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    FB2Loader.m104041f(viewM108791l, viewM103929c, activity, this, fictionBookM104056k, file, fb2DescriptionView, view2);
                }
            });
        }
    }
}
