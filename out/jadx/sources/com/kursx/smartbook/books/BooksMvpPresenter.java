package com.kursx.smartbook.books;

import android.content.Context;
import com.json.C14170v8;
import com.kursx.smartbook.shared.mvp.MvpPresenter;
import com.kursx.smartbook.shared.mvp.MvpView;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0006\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0012\u0010\u0011R\u001c\u0010\u0018\u001a\u00020\u00138&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00060\u00198&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m150671d2 = {"Lcom/kursx/smartbook/books/BooksMvpPresenter;", "Lcom/kursx/smartbook/shared/mvp/MvpView;", "V", "Lcom/kursx/smartbook/shared/mvp/MvpPresenter;", "", C14170v8.h.f104147L, "Lcom/kursx/smartbook/books/BookItem;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(I)Lcom/kursx/smartbook/books/BookItem;", "Landroid/content/Context;", "context", "Lkotlin/Function0;", "", "callback", "r", "(ILandroid/content/Context;Lkotlin/jvm/functions/Function0;)V", "a", "(I)V", "t", "", "h", "()Z", "u", "(Z)V", "hideHeaderHint", "", "e", "()Ljava/util/List;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/List;)V", "bookEntities", "books_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface BooksMvpPresenter<V extends MvpView> extends MvpPresenter<V> {
    /* JADX INFO: renamed from: a */
    void mo100530a(int position);

    /* JADX INFO: renamed from: b */
    void mo100531b(List list);

    /* JADX INFO: renamed from: d */
    BookItem mo100532d(int position);

    /* JADX INFO: renamed from: e */
    List mo100533e();

    /* JADX INFO: renamed from: h */
    boolean mo100534h();

    /* JADX INFO: renamed from: r */
    void mo100535r(int position, Context context, Function0 callback);

    /* JADX INFO: renamed from: t */
    void mo100536t(int position);

    /* JADX INFO: renamed from: u */
    void mo100537u(boolean z2);
}
