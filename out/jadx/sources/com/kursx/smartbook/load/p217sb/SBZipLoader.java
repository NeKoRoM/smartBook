package com.kursx.smartbook.load.p217sb;

import android.view.View;
import com.json.C14170v8;
import com.json.C14330zk;
import com.kursx.smartbook.book.text.SBSecurity;
import com.kursx.smartbook.book.text.Sb2;
import com.kursx.smartbook.common.FileExtension;
import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.p211db.SimpleBookException;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.p211db.repository.BookStatisticsRepository;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.server.Backends;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.shared.BaseActivity;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.kursx.smartbook.shared.files.Files;
import com.kursx.smartbook.shared.model.C15665SB;
import com.kursx.smartbook.shared.routing.Router;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.lingala.zip4j.core.ZipFile;
import net.lingala.zip4j.model.FileHeader;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001BI\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J/\u0010 \u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010$\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J7\u0010*\u001a\u00020)2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u000eH\u0016¢\u0006\u0004\b*\u0010+¨\u0006,"}, m150671d2 = {"Lcom/kursx/smartbook/load/sb/SBZipLoader;", "Lcom/kursx/smartbook/load/sb/SBLoader;", "Lcom/kursx/smartbook/shared/routing/Router;", "router", "Lcom/kursx/smartbook/shared/NetworkManager;", "networkManager", "Lcom/kursx/smartbook/common/files/FilesManager;", "filesManager", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/server/Server;", C14330zk.f104882a, "Lcom/kursx/smartbook/shared/StringResource;", "stringResource", "Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;", "bookStatisticsRepository", "Lcom/kursx/smartbook/server/Backends;", "backends", "<init>", "(Lcom/kursx/smartbook/shared/routing/Router;Lcom/kursx/smartbook/shared/NetworkManager;Lcom/kursx/smartbook/common/files/FilesManager;Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;Lcom/kursx/smartbook/server/Server;Lcom/kursx/smartbook/shared/StringResource;Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;Lcom/kursx/smartbook/server/Backends;)V", "Ljava/io/File;", C14170v8.h.f104164b, "Lcom/kursx/smartbook/book/text/Sb2;", CampaignEx.JSON_KEY_AD_Q, "(Ljava/io/File;)Lcom/kursx/smartbook/book/text/Sb2;", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lcom/kursx/smartbook/shared/model/SB;", "book", "", "language", "Lcom/kursx/smartbook/load/sb/SB2DescriptionView;", "s", "(Landroid/view/View;Ljava/io/File;Lcom/kursx/smartbook/shared/model/SB;Ljava/lang/String;)Lcom/kursx/smartbook/load/sb/SB2DescriptionView;", "Lcom/kursx/smartbook/shared/BaseActivity;", "activity", "r", "(Ljava/io/File;Lcom/kursx/smartbook/shared/BaseActivity;)Lcom/kursx/smartbook/book/text/Sb2;", "Lcom/kursx/smartbook/db/dao/BooksDao;", "booksDao", "bookStatisticsDao", "Lcom/kursx/smartbook/db/table/BookEntity;", TtmlNode.TAG_P, "(Lcom/kursx/smartbook/shared/model/SB;Lcom/kursx/smartbook/shared/BaseActivity;Ljava/io/File;Lcom/kursx/smartbook/db/dao/BooksDao;Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;)Lcom/kursx/smartbook/db/table/BookEntity;", "load_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SBZipLoader extends SBLoader {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SBZipLoader(Router router, NetworkManager networkManager, FilesManager filesManager, FirebaseRemoteConfig remoteConfig, Server server, StringResource stringResource, BookStatisticsRepository bookStatisticsRepository, Backends backends) {
        super(router, networkManager, filesManager, remoteConfig, server, stringResource, bookStatisticsRepository, backends);
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(networkManager, "networkManager");
        Intrinsics.m151744j(filesManager, "filesManager");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(server, "server");
        Intrinsics.m151744j(stringResource, "stringResource");
        Intrinsics.m151744j(bookStatisticsRepository, "bookStatisticsRepository");
        Intrinsics.m151744j(backends, "backends");
    }

    /* JADX INFO: renamed from: q */
    private final Sb2 m104079q(File file) throws Throwable {
        File fileM101111f = getFilesManager().m101111f("temp.sb2");
        Files.f118226a.m108810c(file, fileM101111f);
        ZipFile zipFile = new ZipFile(file);
        zipFile.m161202n(ExtensionsKt.m108733e());
        for (Object obj : zipFile.m161201l()) {
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type net.lingala.zip4j.model.FileHeader");
            FileHeader fileHeader = (FileHeader) obj;
            String strM161349l = fileHeader.m161349l();
            Intrinsics.m151743i(strM161349l, "getFileName(...)");
            FileExtension fileExtension = FileExtension.SB;
            if (StringExtensionsKt.m108763b(strM161349l, fileExtension)) {
                String strM161349l2 = fileHeader.m161349l();
                Intrinsics.m151743i(strM161349l2, "getFileName(...)");
                if (StringsKt.m158007W(strM161349l2, "#", false, 2, null)) {
                    continue;
                } else {
                    String strM161349l3 = fileHeader.m161349l();
                    Intrinsics.m151743i(strM161349l3, "getFileName(...)");
                    if (!StringExtensionsKt.m108764c(strM161349l3, UnityAdsConstants.DefaultUrls.AD_ASSET_PATH)) {
                        FilesManager filesManager = getFilesManager();
                        String strM161349l4 = fileHeader.m161349l();
                        Intrinsics.m151743i(strM161349l4, "getFileName(...)");
                        Files.f118226a.m108811d(filesManager.m101111f(StringsKt.m157963J(strM161349l4, fileExtension.getValue(), "", false, 4, null)));
                        zipFile.m161197h(fileHeader.m161349l(), fileM101111f.getParent());
                        String strM161349l5 = fileHeader.m161349l();
                        Intrinsics.m151743i(strM161349l5, "getFileName(...)");
                        String strJ = StringsKt.m157963J(strM161349l5, fileExtension.getValue(), FileExtension.JPG.getValue(), false, 4, null);
                        if (zipFile.m161200k(strJ) != null) {
                            zipFile.m161197h(strJ, getFilesManager().getDirectoriesManager().m101097o().getAbsolutePath());
                        }
                        Sb2 sb2M100353d = SBSecurity.f106033a.m100353d(new File(fileM101111f.getParent(), fileHeader.m161349l()));
                        new File(fileM101111f.getParent(), fileHeader.m161349l()).delete();
                        return sb2M100353d;
                    }
                }
            }
        }
        throw new SimpleBookException("sb2 unpack error");
    }

    @Override // com.kursx.smartbook.load.p217sb.SBLoader
    /* JADX INFO: renamed from: p */
    public BookEntity mo104073p(C15665SB book, BaseActivity activity, File file, BooksDao booksDao, BookStatisticsRepository bookStatisticsDao) throws Throwable {
        Intrinsics.m151744j(book, "book");
        Intrinsics.m151744j(activity, "activity");
        Intrinsics.m151744j(file, "file");
        Intrinsics.m151744j(booksDao, "booksDao");
        Intrinsics.m151744j(bookStatisticsDao, "bookStatisticsDao");
        File booksDirectory = getFilesManager().getDirectoriesManager().getBooksDirectory();
        ZipFile zipFile = new ZipFile(file);
        zipFile.m161202n(ExtensionsKt.m108733e());
        zipFile.m161195f(booksDirectory.getAbsolutePath());
        new File(booksDirectory, book.mo100357o() + FileExtension.JPG).delete();
        File file2 = new File(booksDirectory, "/sbt/");
        if (new File(booksDirectory, "/sbt/").exists()) {
            File[] fileArrListFiles = file2.listFiles();
            if (fileArrListFiles == null) {
                fileArrListFiles = new File[0];
            }
            for (File file3 : fileArrListFiles) {
                DirectoriesManager directoriesManager = getFilesManager().getDirectoriesManager();
                String name = file3.getName();
                Intrinsics.m151743i(name, "getName(...)");
                FileExtension fileExtension = FileExtension.SBT;
                File file4 = new File(directoriesManager.m101096n(activity, StringsKt.m157963J(name, fileExtension.getValue(), "", false, 4, null)), StringsKt.m157963J(book.getFilename(), FileExtension.SB.getValue(), "", false, 4, null) + fileExtension);
                Files files = Files.f118226a;
                Intrinsics.m151741g(file3);
                files.m108810c(file3, file4);
                file3.delete();
            }
            Files.f118226a.m108811d(file2);
        }
        File file5 = new File(booksDirectory, "/img/");
        file.delete();
        BookEntity bookEntityMo101436b = booksDao.mo101436b(book.getFilename());
        if (bookEntityMo101436b == null) {
            bookEntityMo101436b = SBLoader.INSTANCE.m104075b(booksDao, book);
        } else {
            booksDao.mo101438d(bookEntityMo101436b);
        }
        if (new File(booksDirectory, "/img/").exists()) {
            File[] fileArrListFiles2 = file5.listFiles();
            if (fileArrListFiles2 == null) {
                fileArrListFiles2 = new File[0];
            }
            for (File file6 : fileArrListFiles2) {
                Files files2 = Files.f118226a;
                String strM101713r = bookEntityMo101436b.m101713r();
                String name2 = file6.getName();
                Intrinsics.m151743i(name2, "getName(...)");
                File fileM108813f = files2.m108813f(activity, strM101713r, name2);
                Intrinsics.m151741g(file6);
                files2.m108810c(file6, fileM108813f);
                file6.delete();
            }
            Files.f118226a.m108811d(file5);
        }
        return bookEntityMo101436b;
    }

    @Override // com.kursx.smartbook.load.p217sb.SBLoader
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Sb2 mo104065f(File file, BaseActivity activity) {
        Intrinsics.m151744j(file, "file");
        Intrinsics.m151744j(activity, "activity");
        return m104079q(file);
    }

    @Override // com.kursx.smartbook.load.p217sb.SBLoader
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public SB2DescriptionView mo104066g(View view, File file, C15665SB book, String language) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(file, "file");
        Intrinsics.m151744j(book, "book");
        Intrinsics.m151744j(language, "language");
        return new SB2DescriptionView(view, file, book, getRemoteConfig(), getFilesManager(), language, getBackends());
    }
}
