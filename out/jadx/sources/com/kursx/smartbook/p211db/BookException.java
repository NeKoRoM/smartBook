package com.kursx.smartbook.p211db;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.SBResources;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\b\u0014\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B)\b\u0014\u0012\n\u0010\u0007\u001a\u00060\u0001j\u0002`\u0002\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u000bB\u0011\b\u0014\u0012\u0006\u0010\u0007\u001a\u00020\f¢\u0006\u0004\b\u0005\u0010\rB\u001f\b\u0014\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u0010B\u001b\b\u0014\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u0012B\u0019\b\u0014\u0012\u0006\u0010\u0007\u001a\u00020\u0013\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0005\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u001a\u0082\u0001\n\"#$%&'()*+¨\u0006,"}, m150671d2 = {"Lcom/kursx/smartbook/db/BookException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "errorMessage", "<init>", "(Ljava/lang/String;)V", "e", "defaultMessage", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "(Ljava/lang/Exception;Ljava/lang/String;Lcom/kursx/smartbook/db/table/BookEntity;)V", "", "(Ljava/lang/Throwable;)V", "", "messageCode", "(ILcom/kursx/smartbook/db/table/BookEntity;)V", PglCryptUtils.KEY_MESSAGE, "(Ljava/lang/String;Lcom/kursx/smartbook/db/table/BookEntity;)V", "Ljava/io/IOException;", "(Ljava/io/IOException;Lcom/kursx/smartbook/db/table/BookEntity;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "c", "Lcom/kursx/smartbook/db/table/BookEntity;", "getBookEntity", "()Lcom/kursx/smartbook/db/table/BookEntity;", "setBookEntity", "(Lcom/kursx/smartbook/db/table/BookEntity;)V", "getMessage", "Lcom/kursx/smartbook/db/BookFileSystemException;", "Lcom/kursx/smartbook/db/BookIOException;", "Lcom/kursx/smartbook/db/BookNotFound;", "Lcom/kursx/smartbook/db/BookmarkNotFoundException;", "Lcom/kursx/smartbook/db/BrokenBookException;", "Lcom/kursx/smartbook/db/BrokenZipFile;", "Lcom/kursx/smartbook/db/ChapterNotFound;", "Lcom/kursx/smartbook/db/OutOfMemoryBookException;", "Lcom/kursx/smartbook/db/SimpleBookException;", "Lcom/kursx/smartbook/db/WrongBookFile;", "db_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public abstract class BookException extends Exception {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String errorMessage;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private BookEntity bookEntity;

    /* JADX WARN: Illegal instructions before constructor call */
    private BookException(int i3, BookEntity bookEntity) {
        String string = SBResources.f117956a.m108445f().getString(i3);
        Intrinsics.m151743i(string, "getString(...)");
        this(string, bookEntity, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ BookException(int i3, BookEntity bookEntity, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i3, (i4 & 2) != 0 ? null : bookEntity, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ BookException(int i3, BookEntity bookEntity, DefaultConstructorMarker defaultConstructorMarker) {
        this(i3, bookEntity);
    }

    private BookException(IOException iOException, BookEntity bookEntity) {
        super(iOException);
        this.bookEntity = bookEntity;
        this.errorMessage = iOException.getMessage() + " " + bookEntity.getFilename();
    }

    public /* synthetic */ BookException(IOException iOException, BookEntity bookEntity, DefaultConstructorMarker defaultConstructorMarker) {
        this(iOException, bookEntity);
    }

    private BookException(Exception exc, String str, BookEntity bookEntity) {
        super(exc);
        String message = exc.getMessage();
        this.errorMessage = message != null ? message : str;
        this.bookEntity = bookEntity;
    }

    public /* synthetic */ BookException(Exception exc, String str, BookEntity bookEntity, DefaultConstructorMarker defaultConstructorMarker) {
        this(exc, str, bookEntity);
    }

    private BookException(String str) {
        this.errorMessage = str;
    }

    private BookException(String str, BookEntity bookEntity) {
        this(str, (DefaultConstructorMarker) null);
        this.bookEntity = bookEntity;
    }

    public /* synthetic */ BookException(String str, BookEntity bookEntity, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, bookEntity);
    }

    public /* synthetic */ BookException(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    private BookException(Throwable th) {
        super(th);
        String message = th.getMessage();
        this.errorMessage = message == null ? "" : message;
    }

    public /* synthetic */ BookException(Throwable th, DefaultConstructorMarker defaultConstructorMarker) {
        this(th);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* JADX INFO: renamed from: b */
    public final void m101338b() {
        if ((this instanceof SimpleBookException) || (this instanceof BookIOException)) {
            LoggerKt.m108356c(this, null, 2, null);
        } else {
            printStackTrace();
        }
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.errorMessage;
    }
}
