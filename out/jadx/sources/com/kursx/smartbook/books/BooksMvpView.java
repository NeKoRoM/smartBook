package com.kursx.smartbook.books;

import android.net.Uri;
import androidx.view.result.ActivityResultCallback;
import androidx.view.result.ActivityResultLauncher;
import androidx.view.result.contract.ActivityResultContract;
import com.json.C13832nb;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.shared.mvp.MvpView;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\u0004J\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ;\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u00142\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00102\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0012H&¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m150671d2 = {"Lcom/kursx/smartbook/books/BooksMvpView;", "Lcom/kursx/smartbook/shared/mvp/MvpView;", "", C13832nb.f102296q, "()V", "Landroid/net/Uri;", "uri", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/net/Uri;)V", "z", "K", "L", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "y", "(Lcom/kursx/smartbook/db/table/BookEntity;)V", "Landroidx/activity/result/contract/ActivityResultContract;", "contract", "Landroidx/activity/result/ActivityResultCallback;", "callback", "Landroidx/activity/result/ActivityResultLauncher;", "J", "(Landroidx/activity/result/contract/ActivityResultContract;Landroidx/activity/result/ActivityResultCallback;)Landroidx/activity/result/ActivityResultLauncher;", "books_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface BooksMvpView extends MvpView {

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX INFO: renamed from: J */
    ActivityResultLauncher mo100474J(ActivityResultContract contract, ActivityResultCallback callback);

    /* JADX INFO: renamed from: K */
    void mo100475K();

    /* JADX INFO: renamed from: L */
    void mo100476L();

    /* JADX INFO: renamed from: b */
    void mo100485b(Uri uri);

    /* JADX INFO: renamed from: n */
    void mo100493n();

    /* JADX INFO: renamed from: y */
    void mo100496y(BookEntity bookEntity);

    /* JADX INFO: renamed from: z */
    void mo100497z();
}
