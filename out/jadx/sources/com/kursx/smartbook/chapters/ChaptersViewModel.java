package com.kursx.smartbook.chapters;

import android.content.Context;
import android.content.Intent;
import androidx.p504lifecycle.ViewModel;
import androidx.p504lifecycle.ViewModelKt;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.common.files.FileExtensionsKt;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.shared.BaseActivity;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import dagger.assisted.AssistedFactory;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001:\u0001\"B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, m150671d2 = {"Lcom/kursx/smartbook/chapters/ChaptersViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/kursx/smartbook/chapters/TxtBookUploader;", "uploader", "Lcom/kursx/smartbook/chapters/Sb2BookDownloader;", "downloader", "Lcom/kursx/smartbook/common/files/FilesManager;", "filesManager", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "remoteConfig", "<init>", "(Lcom/kursx/smartbook/chapters/TxtBookUploader;Lcom/kursx/smartbook/chapters/Sb2BookDownloader;Lcom/kursx/smartbook/common/files/FilesManager;Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;)V", "Landroid/content/Context;", "context", "Ljava/io/File;", C14170v8.h.f104164b, "", "l", "(Landroid/content/Context;Ljava/io/File;)V", "Lcom/kursx/smartbook/shared/BaseActivity;", "activity", "Lcom/kursx/smartbook/db/table/BookEntity;", "book", "Lkotlinx/coroutines/Job;", C13832nb.f102296q, "(Lcom/kursx/smartbook/shared/BaseActivity;Lcom/kursx/smartbook/db/table/BookEntity;)Lkotlinx/coroutines/Job;", "c", "Lcom/kursx/smartbook/chapters/TxtBookUploader;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/chapters/Sb2BookDownloader;", "f", "Lcom/kursx/smartbook/common/files/FilesManager;", "g", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "Factory", "chapters_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ChaptersViewModel extends ViewModel {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final TxtBookUploader uploader;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Sb2BookDownloader downloader;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final FilesManager filesManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: loaded from: classes11.dex */
    @AssistedFactory
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"Lcom/kursx/smartbook/chapters/ChaptersViewModel$Factory;", "", "Lcom/kursx/smartbook/chapters/ChaptersViewModel;", "a", "()Lcom/kursx/smartbook/chapters/ChaptersViewModel;", "chapters_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public interface Factory {
        /* JADX INFO: renamed from: a */
        ChaptersViewModel mo99546a();
    }

    public ChaptersViewModel(TxtBookUploader uploader, Sb2BookDownloader downloader, FilesManager filesManager, FirebaseRemoteConfig remoteConfig) {
        Intrinsics.m151744j(uploader, "uploader");
        Intrinsics.m151744j(downloader, "downloader");
        Intrinsics.m151744j(filesManager, "filesManager");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        this.uploader = uploader;
        this.downloader = downloader;
        this.filesManager = filesManager;
        this.remoteConfig = remoteConfig;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public final void m100847l(Context context, File file) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.STREAM", FileExtensionsKt.m101104a(file, context));
        intent.setType("*/*");
        context.startActivity(Intent.createChooser(intent, context.getString(com.kursx.smartbook.shared.R.string.f117675Y)));
    }

    /* JADX INFO: renamed from: n */
    public final Job m100848n(BaseActivity activity, BookEntity book) {
        Intrinsics.m151744j(activity, "activity");
        Intrinsics.m151744j(book, "book");
        return BuildersKt__Builders_commonKt.m158294d(ViewModelKt.m31475a(this), null, null, new ChaptersViewModel$share$1(book, this, activity, null), 3, null);
    }
}
