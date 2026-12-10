package com.kursx.smartbook.books;

import android.content.Context;
import android.view.View;
import android.widget.CheckBox;
import com.afollestad.materialdialogs.MaterialDialog;
import com.afollestad.materialdialogs.customview.DialogCustomViewExtKt;
import com.json.C14170v8;
import com.json.C14330zk;
import com.kursx.smartbook.books.BooksMvpView;
import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.dao.BookmarksDao;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.p211db.repository.BookStatisticsRepository;
import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import com.kursx.smartbook.prefs.KeyValue;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.DialogBuilder;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.files.Files;
import com.kursx.smartbook.shared.mvp.BasePresenter;
import com.kursx.smartbook.shared.mvp.MvpView;
import com.kursx.smartbook.shared.routing.Router;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import dagger.hilt.android.scopes.ActivityScoped;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@ActivityScoped
@Metadata(m150670d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0006\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00028\u00000\u0004Ba\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b \u0010!J-\u0010'\u001a\u00020%2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\"2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020%2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020%2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b+\u0010*R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u00100R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\"\u0010E\u001a\u00020?8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\b7\u0010B\"\u0004\bC\u0010DR(\u0010K\u001a\b\u0012\u0004\u0012\u00020\u001f0F8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\b1\u0010I\"\u0004\b,\u0010J¨\u0006L"}, m150671d2 = {"Lcom/kursx/smartbook/books/BooksPresenter;", "Lcom/kursx/smartbook/books/BooksMvpView;", "V", "Lcom/kursx/smartbook/shared/mvp/BasePresenter;", "Lcom/kursx/smartbook/books/BooksMvpPresenter;", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/db/dao/BookmarksDao;", "bookmarksDao", "Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;", "bookStatisticsRepository", "Lcom/kursx/smartbook/db/dao/BooksDao;", "booksDao", "Lcom/kursx/smartbook/common/files/FilesManager;", "filesManager", "Lcom/kursx/smartbook/common/files/DirectoriesManager;", "directoriesManager", "Lcom/kursx/smartbook/db/DatabaseHelper;", "databaseHelper", "Lcom/kursx/smartbook/shared/routing/Router;", "router", "Lcom/kursx/smartbook/server/Server;", C14330zk.f104882a, "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "analytics", "Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "readingTimeRepository", "<init>", "(Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/db/dao/BookmarksDao;Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;Lcom/kursx/smartbook/db/dao/BooksDao;Lcom/kursx/smartbook/common/files/FilesManager;Lcom/kursx/smartbook/common/files/DirectoriesManager;Lcom/kursx/smartbook/db/DatabaseHelper;Lcom/kursx/smartbook/shared/routing/Router;Lcom/kursx/smartbook/server/Server;Lcom/kursx/smartbook/shared/AnalyticsImpl;Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;)V", "", C14170v8.h.f104147L, "Lcom/kursx/smartbook/books/BookItem;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(I)Lcom/kursx/smartbook/books/BookItem;", "Landroid/content/Context;", "context", "Lkotlin/Function0;", "", "callback", "r", "(ILandroid/content/Context;Lkotlin/jvm/functions/Function0;)V", "a", "(I)V", "t", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/db/dao/BookmarksDao;", "c", "Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;", "Lcom/kursx/smartbook/db/dao/BooksDao;", "e", "Lcom/kursx/smartbook/common/files/FilesManager;", "f", "Lcom/kursx/smartbook/common/files/DirectoriesManager;", "g", "Lcom/kursx/smartbook/db/DatabaseHelper;", "h", "Lcom/kursx/smartbook/shared/routing/Router;", "i", "Lcom/kursx/smartbook/server/Server;", "j", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "", "l", "Z", "()Z", "u", "(Z)V", "hideHeaderHint", "", "m", "Ljava/util/List;", "()Ljava/util/List;", "(Ljava/util/List;)V", "bookEntities", "books_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class BooksPresenter<V extends BooksMvpView> extends BasePresenter<V> implements BooksMvpPresenter<V> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final BookmarksDao bookmarksDao;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final BookStatisticsRepository bookStatisticsRepository;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final BooksDao booksDao;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final FilesManager filesManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final DirectoriesManager directoriesManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final DatabaseHelper databaseHelper;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Router router;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Server server;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final AnalyticsImpl analytics;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final ReadingTimeRepository readingTimeRepository;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private boolean hideHeaderHint;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private List bookEntities;

    public BooksPresenter(Preferences prefs, BookmarksDao bookmarksDao, BookStatisticsRepository bookStatisticsRepository, BooksDao booksDao, FilesManager filesManager, DirectoriesManager directoriesManager, DatabaseHelper databaseHelper, Router router, Server server, AnalyticsImpl analytics, ReadingTimeRepository readingTimeRepository) {
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(bookmarksDao, "bookmarksDao");
        Intrinsics.m151744j(bookStatisticsRepository, "bookStatisticsRepository");
        Intrinsics.m151744j(booksDao, "booksDao");
        Intrinsics.m151744j(filesManager, "filesManager");
        Intrinsics.m151744j(directoriesManager, "directoriesManager");
        Intrinsics.m151744j(databaseHelper, "databaseHelper");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(server, "server");
        Intrinsics.m151744j(analytics, "analytics");
        Intrinsics.m151744j(readingTimeRepository, "readingTimeRepository");
        this.bookmarksDao = bookmarksDao;
        this.bookStatisticsRepository = bookStatisticsRepository;
        this.booksDao = booksDao;
        this.filesManager = filesManager;
        this.directoriesManager = directoriesManager;
        this.databaseHelper = databaseHelper;
        this.router = router;
        this.server = server;
        this.analytics = analytics;
        this.readingTimeRepository = readingTimeRepository;
        this.hideHeaderHint = prefs.m104949j(KeyValue.INSTANCE.m104924x()) || ExtensionsKt.m108735g();
        this.bookEntities = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public static final Unit m100544G(Context context, View view, final BooksPresenter booksPresenter, final BookItem bookItem, final CheckBox checkBox, final Function0 function0, int i3) {
        MaterialDialog materialDialogM43401q = MaterialDialog.m43401q(MaterialDialog.m43403v(DialogCustomViewExtKt.m43438b(DialogBuilder.f117290a.m108233d(context), null, view, false, false, false, false, 61, null), Integer.valueOf(com.kursx.smartbook.shared.R.string.f117887v0), null, new Function1() { // from class: com.kursx.smartbook.books.i0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BooksPresenter.m100545H(this.f106354b, bookItem, checkBox, function0, (MaterialDialog) obj);
            }
        }, 2, null), Integer.valueOf(com.kursx.smartbook.shared.R.string.f117621S), null, null, 6, null);
        if (i3 > 90) {
            MaterialDialog.m43402s(materialDialogM43401q, Integer.valueOf(com.kursx.smartbook.shared.R.string.f117513G), null, new Function1() { // from class: com.kursx.smartbook.books.j0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BooksPresenter.m100546I(this.f106360b, bookItem, (MaterialDialog) obj);
                }
            }, 2, null);
        }
        materialDialogM43401q.show();
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public static final Unit m100545H(BooksPresenter booksPresenter, BookItem bookItem, CheckBox checkBox, Function0 function0, MaterialDialog it) throws IOException {
        Intrinsics.m151744j(it, "it");
        booksPresenter.booksDao.mo101443i(bookItem.getBookEntity());
        booksPresenter.getBookEntities().remove(bookItem);
        booksPresenter.filesManager.m101115k(bookItem.getBookEntity().m101719x()).delete();
        Files files = Files.f118226a;
        files.m108812e(booksPresenter.filesManager.m101111f(bookItem.getBookEntity().getFilename()));
        files.m108812e(booksPresenter.directoriesManager.m101087b(bookItem.getBookEntity().m101713r()));
        if (checkBox.isChecked()) {
            booksPresenter.bookmarksDao.mo101419n(bookItem.getBookEntity().getFilename());
        }
        function0.invoke();
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public static final Unit m100546I(final BooksPresenter booksPresenter, BookItem bookItem, MaterialDialog it) {
        Intrinsics.m151744j(it, "it");
        MvpView.DefaultImpls.m108891d(booksPresenter.mo108887s(), new BooksPresenter$deleteBook$2$1$1(booksPresenter, bookItem, null), new Function1() { // from class: com.kursx.smartbook.books.k0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BooksPresenter.m100547J(this.f106363b, (Unit) obj);
            }
        }, false, 4, null);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public static final Unit m100547J(BooksPresenter booksPresenter, Unit it) {
        Intrinsics.m151744j(it, "it");
        ((BooksMvpView) booksPresenter.mo108887s()).mo100475K();
        ((BooksMvpView) booksPresenter.mo108887s()).mo100476L();
        return Unit.f175455a;
    }

    @Override // com.kursx.smartbook.books.BooksMvpPresenter
    /* JADX INFO: renamed from: a */
    public void mo100530a(int position) {
        BookItem bookItemMo100532d = mo100532d(position);
        this.analytics.mo101014a("BOOKS_CLICK", TuplesKt.m150704a("language", bookItemMo100532d.getBookEntity().m101715t()), TuplesKt.m150704a("name_id", bookItemMo100532d.getBookEntity().m101713r()));
        Router.DefaultImpls.m108932a(this.router, bookItemMo100532d.getBookEntity().getFilename(), false, false, CollectionsKt.m151042n(), null, 16, null);
    }

    @Override // com.kursx.smartbook.books.BooksMvpPresenter
    /* JADX INFO: renamed from: b */
    public void mo100531b(List list) {
        Intrinsics.m151744j(list, "<set-?>");
        this.bookEntities = list;
    }

    @Override // com.kursx.smartbook.books.BooksMvpPresenter
    /* JADX INFO: renamed from: d */
    public BookItem mo100532d(int position) {
        return (BookItem) getBookEntities().get(position - (!getHideHeaderHint() ? 1 : 0));
    }

    @Override // com.kursx.smartbook.books.BooksMvpPresenter
    /* JADX INFO: renamed from: e, reason: from getter */
    public List getBookEntities() {
        return this.bookEntities;
    }

    @Override // com.kursx.smartbook.books.BooksMvpPresenter
    /* JADX INFO: renamed from: h, reason: from getter */
    public boolean getHideHeaderHint() {
        return this.hideHeaderHint;
    }

    @Override // com.kursx.smartbook.books.BooksMvpPresenter
    /* JADX INFO: renamed from: r */
    public void mo100535r(int position, final Context context, final Function0 callback) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(callback, "callback");
        final View viewInflate = View.inflate(context, R.layout.f106295c, null);
        final BookItem bookItemMo100532d = mo100532d(position);
        final CheckBox checkBox = (CheckBox) viewInflate.findViewById(R.id.f106272f);
        if (this.bookmarksDao.mo101408c(bookItemMo100532d.getBookEntity().getFilename())) {
            Intrinsics.m151741g(checkBox);
            ViewExtensionsKt.m108797r(checkBox);
            checkBox.setChecked(true);
        }
        MvpView.DefaultImpls.m108891d(mo108887s(), new BooksPresenter$deleteBook$1(this, bookItemMo100532d, null), new Function1() { // from class: com.kursx.smartbook.books.h0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BooksPresenter.m100544G(context, viewInflate, this, bookItemMo100532d, checkBox, callback, ((Integer) obj).intValue());
            }
        }, false, 4, null);
    }

    @Override // com.kursx.smartbook.books.BooksMvpPresenter
    /* JADX INFO: renamed from: t */
    public void mo100536t(int position) {
        ((BooksMvpView) mo108887s()).mo100496y(mo100532d(position).getBookEntity());
    }

    @Override // com.kursx.smartbook.books.BooksMvpPresenter
    /* JADX INFO: renamed from: u */
    public void mo100537u(boolean z2) {
        this.hideHeaderHint = z2;
    }
}
