package com.kursx.smartbook.load.p217sb;

import android.view.View;
import com.google.gson.Gson;
import com.json.C14170v8;
import com.json.C14330zk;
import com.kursx.smartbook.book.text.SBSecurity;
import com.kursx.smartbook.common.FileExtension;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.load.BookLoader;
import com.kursx.smartbook.load.LoadActivity;
import com.kursx.smartbook.load.R;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.p211db.repository.BookStatisticsRepository;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.p211db.table.LangEntity;
import com.kursx.smartbook.server.Backends;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.shared.BaseActivity;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.extensions.ActivityExtensionsKt;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.files.Files;
import com.kursx.smartbook.shared.model.BookConfig;
import com.kursx.smartbook.shared.model.C15665SB;
import com.kursx.smartbook.shared.model.Chapter;
import com.kursx.smartbook.shared.model.ChapterConfig;
import com.kursx.smartbook.shared.model.Lang;
import com.kursx.smartbook.shared.mvp.MvpView;
import com.kursx.smartbook.shared.routing.Router;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import net.lingala.zip4j.core.ZipFile;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0016\u0018\u0000 82\u00020\u0001:\u0001JBI\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010 \u001a\u00020\u001f2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b \u0010!J/\u0010%\u001a\u00020$2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b%\u0010&J\u001f\u0010(\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010#\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J7\u0010.\u001a\u00020-2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020'2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020\u000eH\u0016¢\u0006\u0004\b.\u0010/R\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0015\u00100\u001a\u0004\b1\u00102R\u001a\u0010\u0005\u001a\u00020\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b%\u00103\u001a\u0004\b4\u00105R\u001a\u0010\u0007\u001a\u00020\u00068\u0004X\u0084\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001a\u0010\t\u001a\u00020\b8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u001a\u0010\u000b\u001a\u00020\n8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u001a\u0010\r\u001a\u00020\f8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b(\u0010B\u001a\u0004\bC\u0010DR\u001a\u0010\u000f\u001a\u00020\u000e8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b \u0010E\u001a\u0004\bF\u0010GR\u001a\u0010\u0011\u001a\u00020\u00108\u0004X\u0084\u0004¢\u0006\f\n\u0004\bF\u0010H\u001a\u0004\b>\u0010I¨\u0006K"}, m150671d2 = {"Lcom/kursx/smartbook/load/sb/SBLoader;", "Lcom/kursx/smartbook/load/BookLoader;", "Lcom/kursx/smartbook/shared/routing/Router;", "router", "Lcom/kursx/smartbook/shared/NetworkManager;", "networkManager", "Lcom/kursx/smartbook/common/files/FilesManager;", "filesManager", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/server/Server;", C14330zk.f104882a, "Lcom/kursx/smartbook/shared/StringResource;", "stringResource", "Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;", "bookStatisticsRepository", "Lcom/kursx/smartbook/server/Backends;", "backends", "<init>", "(Lcom/kursx/smartbook/shared/routing/Router;Lcom/kursx/smartbook/shared/NetworkManager;Lcom/kursx/smartbook/common/files/FilesManager;Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;Lcom/kursx/smartbook/server/Server;Lcom/kursx/smartbook/shared/StringResource;Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;Lcom/kursx/smartbook/server/Backends;)V", "", "a", "()I", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Ljava/io/File;", C14170v8.h.f104164b, "Lcom/kursx/smartbook/shared/model/SB;", "book", "", "language", "Lcom/kursx/smartbook/load/sb/SBDescriptionView;", "g", "(Landroid/view/View;Ljava/io/File;Lcom/kursx/smartbook/shared/model/SB;Ljava/lang/String;)Lcom/kursx/smartbook/load/sb/SBDescriptionView;", "Lcom/kursx/smartbook/load/LoadActivity;", "activity", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/io/File;Lcom/kursx/smartbook/load/LoadActivity;Landroid/view/View;Ljava/lang/String;)V", "Lcom/kursx/smartbook/shared/BaseActivity;", "f", "(Ljava/io/File;Lcom/kursx/smartbook/shared/BaseActivity;)Lcom/kursx/smartbook/shared/model/SB;", "Lcom/kursx/smartbook/db/dao/BooksDao;", "booksDao", "bookStatisticsDao", "Lcom/kursx/smartbook/db/table/BookEntity;", TtmlNode.TAG_P, "(Lcom/kursx/smartbook/shared/model/SB;Lcom/kursx/smartbook/shared/BaseActivity;Ljava/io/File;Lcom/kursx/smartbook/db/dao/BooksDao;Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;)Lcom/kursx/smartbook/db/table/BookEntity;", "Lcom/kursx/smartbook/shared/routing/Router;", "getRouter", "()Lcom/kursx/smartbook/shared/routing/Router;", "Lcom/kursx/smartbook/shared/NetworkManager;", "j", "()Lcom/kursx/smartbook/shared/NetworkManager;", "c", "Lcom/kursx/smartbook/common/files/FilesManager;", "i", "()Lcom/kursx/smartbook/common/files/FilesManager;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", CampaignEx.JSON_KEY_AD_K, "()Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "e", "Lcom/kursx/smartbook/server/Server;", "l", "()Lcom/kursx/smartbook/server/Server;", "Lcom/kursx/smartbook/shared/StringResource;", "m", "()Lcom/kursx/smartbook/shared/StringResource;", "Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;", "h", "()Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;", "Lcom/kursx/smartbook/server/Backends;", "()Lcom/kursx/smartbook/server/Backends;", "Companion", "load_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public class SBLoader extends BookLoader {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Router router;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final NetworkManager networkManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final FilesManager filesManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Server server;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final StringResource stringResource;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final BookStatisticsRepository bookStatisticsRepository;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Backends backends;

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"Lcom/kursx/smartbook/load/sb/SBLoader$Companion;", "", "<init>", "()V", "Lcom/kursx/smartbook/shared/model/SB;", "book", "", "Lcom/kursx/smartbook/shared/model/ChapterConfig;", "a", "(Lcom/kursx/smartbook/shared/model/SB;)Ljava/util/List;", "Lcom/kursx/smartbook/db/dao/BooksDao;", "booksDao", "sb", "Lcom/kursx/smartbook/db/table/BookEntity;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/kursx/smartbook/db/dao/BooksDao;Lcom/kursx/smartbook/shared/model/SB;)Lcom/kursx/smartbook/db/table/BookEntity;", "load_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final List m104074a(C15665SB book) {
            Intrinsics.m151744j(book, "book");
            ArrayList arrayList = new ArrayList();
            Iterable chapters = book.getChapters();
            if (chapters == null) {
                chapters = CollectionsKt.m151042n();
            }
            Iterator it = chapters.iterator();
            int i3 = 0;
            while (it.hasNext()) {
                arrayList.add(new ChapterConfig((Chapter) it.next(), i3));
                i3++;
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: b */
        public final BookEntity m104075b(BooksDao booksDao, C15665SB sb) {
            Intrinsics.m151744j(booksDao, "booksDao");
            Intrinsics.m151744j(sb, "sb");
            Direction directionM108860a = sb.m108860a();
            String config = sb.getConfig();
            if (config == null) {
                config = new Gson().m87090v(new BookConfig(m104074a(sb)));
            }
            String str = config;
            String from = directionM108860a.getFrom();
            String name = sb.getName();
            String author = sb.getAuthor();
            String filename = sb.getFilename();
            Intrinsics.m151741g(str);
            BookEntity bookEntity = new BookEntity(from, name, author, filename, str, null, 32, null);
            bookEntity.m101685R(sb.getHash());
            bookEntity.m101695a0(directionM108860a.getTo());
            bookEntity.m101693Z(sb.m108881w());
            bookEntity.m101691X(sb.getPremium());
            bookEntity.m101699c0(sb.getVersion());
            bookEntity.m101701d0(sb.getIsWrapped());
            List listM108868i = sb.m108868i();
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listM108868i, 10));
            Iterator it = listM108868i.iterator();
            while (it.hasNext()) {
                arrayList.add(new LangEntity((Lang) it.next(), bookEntity));
            }
            bookEntity.m101686S(arrayList);
            booksDao.mo101449o(bookEntity);
            return bookEntity;
        }
    }

    public SBLoader(Router router, NetworkManager networkManager, FilesManager filesManager, FirebaseRemoteConfig remoteConfig, Server server, StringResource stringResource, BookStatisticsRepository bookStatisticsRepository, Backends backends) {
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(networkManager, "networkManager");
        Intrinsics.m151744j(filesManager, "filesManager");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(server, "server");
        Intrinsics.m151744j(stringResource, "stringResource");
        Intrinsics.m151744j(bookStatisticsRepository, "bookStatisticsRepository");
        Intrinsics.m151744j(backends, "backends");
        this.router = router;
        this.networkManager = networkManager;
        this.filesManager = filesManager;
        this.remoteConfig = remoteConfig;
        this.server = server;
        this.stringResource = stringResource;
        this.bookStatisticsRepository = bookStatisticsRepository;
        this.backends = backends;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final void m104062n(final LoadActivity loadActivity, C15665SB c15665sb, final SBLoader sBLoader, File file, View view) {
        ViewExtensionsKt.m108797r(ActivityExtensionsKt.m108698e(loadActivity, R.id.f111089o));
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        MvpView.DefaultImpls.m108891d(loadActivity, new SBLoader$initView$1$1(c15665sb, sBLoader, file, objectRef, loadActivity, null), new Function1() { // from class: com.kursx.smartbook.load.sb.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SBLoader.m104063o(loadActivity, sBLoader, objectRef, (String) obj);
            }
        }, false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final Unit m104063o(LoadActivity loadActivity, SBLoader sBLoader, Ref.ObjectRef objectRef, String str) {
        if (str == null) {
            loadActivity.setResult(LoadActivity.INSTANCE.m103991a(), loadActivity.getIntent());
            Router router = sBLoader.router;
            Object obj = objectRef.f175969b;
            Intrinsics.m151741g(obj);
            String filename = ((BookEntity) obj).getFilename();
            boolean booleanExtra = loadActivity.getIntent().getBooleanExtra("READER", false);
            List integerArrayListExtra = loadActivity.getIntent().getIntegerArrayListExtra("CHAPTERS_PATH");
            if (integerArrayListExtra == null) {
                integerArrayListExtra = CollectionsKt.m151042n();
            }
            Router.DefaultImpls.m108932a(router, filename, true, booleanExtra, integerArrayListExtra, null, 16, null);
        } else {
            loadActivity.mo102099r(str);
        }
        return Unit.f175455a;
    }

    @Override // com.kursx.smartbook.load.BookLoader
    /* JADX INFO: renamed from: a */
    public int mo103938a() {
        return R.layout.f111094c;
    }

    @Override // com.kursx.smartbook.load.BookLoader
    /* JADX INFO: renamed from: b */
    public void mo103939b(final File file, final LoadActivity activity, View view, String language) {
        Intrinsics.m151744j(file, "file");
        Intrinsics.m151744j(activity, "activity");
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(language, "language");
        final C15665SB c15665sbMo104065f = mo104065f(file, activity);
        View viewM108791l = ViewExtensionsKt.m108791l(mo104066g(view, file, c15665sbMo104065f, language).getView(), R.id.f111088n);
        ViewExtensionsKt.m108797r(viewM108791l);
        viewM108791l.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.load.sb.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SBLoader.m104062n(activity, c15665sbMo104065f, this, file, view2);
            }
        });
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    protected final Backends getBackends() {
        return this.backends;
    }

    /* JADX INFO: renamed from: f */
    public C15665SB mo104065f(File file, BaseActivity activity) {
        Intrinsics.m151744j(file, "file");
        Intrinsics.m151744j(activity, "activity");
        return SBSecurity.f106033a.m100354e(file);
    }

    /* JADX INFO: renamed from: g */
    public SBDescriptionView mo104066g(View view, File file, C15665SB book, String language) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(file, "file");
        Intrinsics.m151744j(book, "book");
        Intrinsics.m151744j(language, "language");
        return new SBDescriptionView(view, file, book, this.remoteConfig, this.filesManager, language, this.backends);
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    protected final BookStatisticsRepository getBookStatisticsRepository() {
        return this.bookStatisticsRepository;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    protected final FilesManager getFilesManager() {
        return this.filesManager;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    protected final NetworkManager getNetworkManager() {
        return this.networkManager;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    protected final FirebaseRemoteConfig getRemoteConfig() {
        return this.remoteConfig;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    protected final Server getServer() {
        return this.server;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    protected final StringResource getStringResource() {
        return this.stringResource;
    }

    /* JADX INFO: renamed from: p */
    public BookEntity mo104073p(C15665SB book, BaseActivity activity, File file, BooksDao booksDao, BookStatisticsRepository bookStatisticsDao) throws Throwable {
        Intrinsics.m151744j(book, "book");
        Intrinsics.m151744j(activity, "activity");
        Intrinsics.m151744j(file, "file");
        Intrinsics.m151744j(booksDao, "booksDao");
        Intrinsics.m151744j(bookStatisticsDao, "bookStatisticsDao");
        String name = file.getName();
        Intrinsics.m151743i(name, "getName(...)");
        if (StringExtensionsKt.m108763b(name, FileExtension.SB2)) {
            new ZipFile(file).m161195f(this.filesManager.getDirectoriesManager().getBooksDirectory().getAbsolutePath());
            new File(this.filesManager.getDirectoriesManager().getBooksDirectory(), book.mo100357o() + FileExtension.JPG).delete();
        } else {
            String name2 = file.getName();
            Intrinsics.m151743i(name2, "getName(...)");
            if (StringExtensionsKt.m108763b(name2, FileExtension.SB) && !Intrinsics.m151739e(this.filesManager.m101111f(book.getFilename()).getAbsolutePath(), file.getAbsolutePath())) {
                Files.f118226a.m108810c(file, this.filesManager.m101111f(book.getFilename()));
                file.delete();
            }
        }
        BookEntity bookEntityMo101436b = booksDao.mo101436b(book.getFilename());
        if (bookEntityMo101436b == null) {
            return INSTANCE.m104075b(booksDao, book);
        }
        String name3 = file.getName();
        Intrinsics.m151743i(name3, "getName(...)");
        if (StringExtensionsKt.m108763b(name3, FileExtension.SB)) {
            bookEntityMo101436b.m101680M(new BookConfig(INSTANCE.m104074a(book)));
        }
        booksDao.mo101438d(bookEntityMo101436b);
        return bookEntityMo101436b;
    }
}
