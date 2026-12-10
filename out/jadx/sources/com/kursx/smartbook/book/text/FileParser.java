package com.kursx.smartbook.book.text;

import com.json.C14170v8;
import com.kursx.fb2.FictionBook;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.p211db.BookNotFound;
import com.kursx.smartbook.p211db.OutOfMemoryBookException;
import com.kursx.smartbook.p211db.SimpleBookException;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import javax.xml.parsers.ParserConfigurationException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.p414sf.jazzlib.ZipFile;
import nl.siegmann.epublib.domain.EpubBook;
import nl.siegmann.epublib.epub.EpubFileReader;
import org.xml.sax.SAXException;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m150671d2 = {"Lcom/kursx/smartbook/book/text/FileParser;", "", "<init>", "()V", "Ljava/io/File;", C14170v8.h.f104164b, "Lcom/kursx/fb2/FictionBook;", "c", "(Ljava/io/File;)Lcom/kursx/fb2/FictionBook;", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "Lcom/kursx/smartbook/common/files/FilesManager;", "filesManager", "Lnl/siegmann/epublib/domain/EpubBook;", "a", "(Lcom/kursx/smartbook/db/table/BookEntity;Lcom/kursx/smartbook/common/files/FilesManager;)Lnl/siegmann/epublib/domain/EpubBook;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/io/File;)Lnl/siegmann/epublib/domain/EpubBook;", "book-text_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class FileParser {

    /* JADX INFO: renamed from: a */
    public static final FileParser f106021a = new FileParser();

    private FileParser() {
    }

    /* JADX INFO: renamed from: a */
    public final EpubBook m100330a(BookEntity bookEntity, FilesManager filesManager) throws OutOfMemoryBookException {
        Intrinsics.m151744j(bookEntity, "bookEntity");
        Intrinsics.m151744j(filesManager, "filesManager");
        try {
            return m100331b(filesManager.m101111f(bookEntity.getFilename()));
        } catch (OutOfMemoryError e3) {
            throw new OutOfMemoryBookException(e3);
        }
    }

    /* JADX INFO: renamed from: b */
    public final EpubBook m100331b(File file) throws BookNotFound, SimpleBookException {
        Intrinsics.m151744j(file, "file");
        try {
            EpubBook epubBookM161852h = new EpubFileReader().m161852h(new ZipFile(file), C16907C.UTF8_NAME);
            Intrinsics.m151743i(epubBookM161852h, "readEpubLazy(...)");
            return epubBookM161852h;
        } catch (FileNotFoundException e3) {
            e3.printStackTrace();
            throw BookNotFound.f107634d;
        } catch (IOException e4) {
            e4.printStackTrace();
            String message = e4.getMessage();
            if (message == null) {
                message = "IOException";
            }
            throw new SimpleBookException(message);
        }
    }

    /* JADX INFO: renamed from: c */
    public final FictionBook m100332c(File file) throws BookNotFound, SimpleBookException, OutOfMemoryBookException {
        Intrinsics.m151744j(file, "file");
        try {
            return new FictionBook(file);
        } catch (FileNotFoundException e3) {
            e3.printStackTrace();
            throw BookNotFound.f107634d;
        } catch (IOException e4) {
            e4.printStackTrace();
            throw new SimpleBookException(e4, "IOException", null, 4, null);
        } catch (OutOfMemoryError e5) {
            e5.printStackTrace();
            throw new OutOfMemoryBookException(e5);
        } catch (ParserConfigurationException e6) {
            e6.printStackTrace();
            throw new SimpleBookException(e6, "ParserConfigurationException", null, 4, null);
        } catch (SAXException e7) {
            e7.printStackTrace();
            throw new SimpleBookException(e7, "SAXException", null, 4, null);
        }
    }
}
