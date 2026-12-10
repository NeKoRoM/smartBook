package com.kursx.smartbook.reader.provider.source;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C14170v8;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.reader.binder.ReaderItemBinder;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\u0006H&¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H$¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u001a\u0010\u0012R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u001c¨\u0006\u001e"}, m150671d2 = {"Lcom/kursx/smartbook/reader/provider/source/ChapterTextProvider;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "Lcom/kursx/smartbook/db/table/BookEntity;", "book", "", "", "chaptersPath", "<init>", "(Lcom/kursx/smartbook/db/table/BookEntity;Ljava/util/List;)V", "index", "", "g", "(I)Ljava/lang/String;", C14170v8.h.f104147L, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(I)Ljava/lang/Object;", "e", "()Ljava/util/List;", "f", "()I", "a", "Lcom/kursx/smartbook/db/table/BookEntity;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/kursx/smartbook/db/table/BookEntity;", "Ljava/util/List;", "c", "Lcom/kursx/smartbook/reader/binder/ReaderItemBinder;", "()Lcom/kursx/smartbook/reader/binder/ReaderItemBinder;", "binder", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public abstract class ChapterTextProvider<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final BookEntity book;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final List chaptersPath;

    public ChapterTextProvider(BookEntity book, List chaptersPath) {
        Intrinsics.m151744j(book, "book");
        Intrinsics.m151744j(chaptersPath, "chaptersPath");
        this.book = book;
        this.chaptersPath = chaptersPath;
    }

    /* JADX INFO: renamed from: a */
    public abstract ReaderItemBinder mo105810a();

    /* JADX INFO: renamed from: b, reason: from getter */
    public final BookEntity getBook() {
        return this.book;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final List getChaptersPath() {
        return this.chaptersPath;
    }

    /* JADX INFO: renamed from: d */
    public abstract Object mo105813d(int position);

    /* JADX INFO: renamed from: e */
    protected abstract List mo105814e();

    /* JADX INFO: renamed from: f */
    public final int m105815f() {
        return mo105814e().size();
    }

    /* JADX INFO: renamed from: g */
    public final String m105816g(int index) {
        return mo105810a().mo105242a(mo105813d(index));
    }
}
