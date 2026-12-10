package com.kursx.smartbook.p211db;

import android.content.Context;
import com.kursx.smartbook.shared.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"Lcom/kursx/smartbook/db/BookException;", "Landroid/content/Context;", "context", "", "a", "(Lcom/kursx/smartbook/db/BookException;Landroid/content/Context;)Ljava/lang/String;", "db_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class BookExceptionKt {
    /* JADX INFO: renamed from: a */
    public static final String m101339a(BookException bookException, Context context) {
        Intrinsics.m151744j(bookException, "<this>");
        Intrinsics.m151744j(context, "context");
        if (bookException instanceof OutOfMemoryBookException) {
            return context.getString(R.string.f117709b5) + "\n" + bookException.getMessage();
        }
        if (bookException instanceof BookFileSystemException) {
            return "File system error";
        }
        if (bookException instanceof BookNotFound) {
            String string = context.getString(R.string.f117495E);
            Intrinsics.m151743i(string, "getString(...)");
            return string;
        }
        if (bookException instanceof BrokenBookException) {
            String string2 = context.getString(R.string.f117585O);
            Intrinsics.m151743i(string2, "getString(...)");
            return string2;
        }
        if (bookException instanceof ChapterNotFound) {
            String message = bookException.getMessage();
            return message == null ? "" : message;
        }
        if (bookException instanceof SimpleBookException) {
            String message2 = bookException.getMessage();
            return message2 == null ? "BookException" : message2;
        }
        if (bookException instanceof BookIOException) {
            String message3 = bookException.getMessage();
            return message3 == null ? "BookIOException" : message3;
        }
        if (bookException instanceof BookmarkNotFoundException) {
            String string3 = context.getString(R.string.f117549K);
            Intrinsics.m151743i(string3, "getString(...)");
            return string3;
        }
        if (!(bookException instanceof BrokenZipFile)) {
            if (bookException instanceof WrongBookFile) {
                return "Wrong epub file. Send it to kursxinc@gmail.com";
            }
            throw new NoWhenBranchMatchedException();
        }
        return "Broken Epub File: " + bookException.getMessage();
    }
}
