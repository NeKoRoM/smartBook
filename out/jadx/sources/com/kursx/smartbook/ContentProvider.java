package com.kursx.smartbook;

import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.graphics.drawable.DrawableKt;
import com.google.android.gms.drive.DriveFile;
import com.json.C14170v8;
import com.kursx.smartbook.common.ContextExtensionsKt;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.database.dao.BookStatisticsDao;
import com.kursx.smartbook.p211db.dao.BookmarksDao;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.files.Files;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import dagger.hilt.EntryPoint;
import dagger.hilt.InstallIn;
import dagger.hilt.android.EntryPointAccessors;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlinx.coroutines.BuildersKt__BuildersKt;

/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 72\u00020\u0001:\u000289B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006JQ\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\b\u001a\u00020\u00072\u0010\u0010\u000b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\n\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\n2\u0010\u0010\r\u001a\f\u0012\u0006\b\u0001\u0012\u00020\n\u0018\u00010\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\n2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J3\u0010\u001a\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\n2\u0010\u0010\r\u001a\f\u0012\u0006\b\u0001\u0012\u00020\n\u0018\u00010\tH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ=\u0010\u001c\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\f\u001a\u0004\u0018\u00010\n2\u0010\u0010\r\u001a\f\u0012\u0006\b\u0001\u0012\u00020\n\u0018\u00010\tH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\u001f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\nH\u0016¢\u0006\u0004\b \u0010!R\u001b\u0010'\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R#\u0010,\u001a\n (*\u0004\u0018\u00010\n0\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010$\u001a\u0004\b*\u0010+R\u001b\u00101\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010$\u001a\u0004\b/\u00100R\u001b\u00106\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u0010$\u001a\u0004\b4\u00105¨\u0006:"}, m150671d2 = {"Lcom/kursx/smartbook/ContentProvider;", "Landroid/content/ContentProvider;", "<init>", "()V", "", "onCreate", "()Z", "Landroid/net/Uri;", "uri", "", "", "projection", "selection", "selectionArgs", "sortOrder", "Landroid/database/Cursor;", "query", "(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;", "getType", "(Landroid/net/Uri;)Ljava/lang/String;", "Landroid/content/ContentValues;", "values", "", "l", "(Landroid/net/Uri;Landroid/content/ContentValues;)Ljava/lang/Void;", "", "delete", "(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I", "update", "(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I", C14170v8.a.f104004s, "Landroid/os/ParcelFileDescriptor;", "openFile", "(Landroid/net/Uri;Ljava/lang/String;)Landroid/os/ParcelFileDescriptor;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/Lazy;", CampaignEx.JSON_KEY_AD_K, "()J", "version", "kotlin.jvm.PlatformType", "c", "h", "()Ljava/lang/String;", "authority", "Landroid/content/UriMatcher;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "j", "()Landroid/content/UriMatcher;", "uriMatcher", "Lcom/kursx/smartbook/ContentProvider$ContentProviderEntryPoint;", "f", "i", "()Lcom/kursx/smartbook/ContentProvider$ContentProviderEntryPoint;", "entryPoint", "g", "ContentProviderEntryPoint", "Companion", "app_googleRelease"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ContentProvider extends android.content.ContentProvider {

    /* JADX INFO: renamed from: h */
    public static final int f105140h = 8;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Lazy version = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Long.valueOf(ContentProvider.m99378n(this.f105649b));
        }
    });

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Lazy authority = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ContentProvider.m99371f(this.f106014b);
        }
    });

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Lazy uriMatcher = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.c
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ContentProvider.m99377m(this.f106382b);
        }
    });

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Lazy entryPoint = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.d
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ContentProvider.m99372g(this.f107121b);
        }
    });

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m150671d2 = {"Lcom/kursx/smartbook/ContentProvider$ContentProviderEntryPoint;", "", "Lcom/kursx/smartbook/database/dao/BookStatisticsDao;", "e", "()Lcom/kursx/smartbook/database/dao/BookStatisticsDao;", "Lcom/kursx/smartbook/db/dao/BooksDao;", "h", "()Lcom/kursx/smartbook/db/dao/BooksDao;", "Lcom/kursx/smartbook/db/dao/BookmarksDao;", "c", "()Lcom/kursx/smartbook/db/dao/BookmarksDao;", "Lcom/kursx/smartbook/shared/StringResource;", "g", "()Lcom/kursx/smartbook/shared/StringResource;", "Lcom/kursx/smartbook/common/files/FilesManager;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/kursx/smartbook/common/files/FilesManager;", "app_googleRelease"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    @InstallIn
    @EntryPoint
    public interface ContentProviderEntryPoint {
        /* JADX INFO: renamed from: c */
        BookmarksDao mo99380c();

        /* JADX INFO: renamed from: d */
        FilesManager mo99381d();

        /* JADX INFO: renamed from: e */
        BookStatisticsDao mo99382e();

        /* JADX INFO: renamed from: g */
        StringResource mo99383g();

        /* JADX INFO: renamed from: h */
        BooksDao mo99384h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final String m99371f(ContentProvider contentProvider) {
        Context context = contentProvider.getContext();
        Intrinsics.m151741g(context);
        return context.getPackageName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final ContentProviderEntryPoint m99372g(ContentProvider contentProvider) {
        Context context = contentProvider.getContext();
        Intrinsics.m151741g(context);
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        return (ContentProviderEntryPoint) EntryPointAccessors.m143729a(applicationContext, ContentProviderEntryPoint.class);
    }

    /* JADX INFO: renamed from: h */
    private final String m99373h() {
        return (String) this.authority.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public final ContentProviderEntryPoint m99374i() {
        return (ContentProviderEntryPoint) this.entryPoint.getValue();
    }

    /* JADX INFO: renamed from: j */
    private final UriMatcher m99375j() {
        return (UriMatcher) this.uriMatcher.getValue();
    }

    /* JADX INFO: renamed from: k */
    private final long m99376k() {
        return ((Number) this.version.getValue()).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final UriMatcher m99377m(ContentProvider contentProvider) {
        UriMatcher uriMatcher = new UriMatcher(-1);
        uriMatcher.addURI(contentProvider.m99373h(), "books", 0);
        uriMatcher.addURI(contentProvider.m99373h(), "cover/default_image_id", 2);
        uriMatcher.addURI(contentProvider.m99373h(), "cover/*", 1);
        return uriMatcher;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final long m99378n(ContentProvider contentProvider) {
        Context context = contentProvider.getContext();
        Intrinsics.m151741g(context);
        return ContextExtensionsKt.m101035g(context);
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String selection, String[] selectionArgs) {
        Intrinsics.m151744j(uri, "uri");
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        Intrinsics.m151744j(uri, "uri");
        String string = uri.toString();
        Intrinsics.m151743i(string, "toString(...)");
        if (!new Regex("content://" + m99373h() + "/cover/.*").m157911i(string)) {
            return null;
        }
        return "vnd.android.cursor.item/" + m99373h() + ".files";
    }

    @Override // android.content.ContentProvider
    public /* bridge */ /* synthetic */ Uri insert(Uri uri, ContentValues contentValues) {
        return (Uri) m99379l(uri, contentValues);
    }

    /* JADX INFO: renamed from: l */
    public Void m99379l(Uri uri, ContentValues values) {
        Intrinsics.m151744j(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public ParcelFileDescriptor openFile(Uri uri, String mode) throws FileNotFoundException {
        Intrinsics.m151744j(uri, "uri");
        Intrinsics.m151744j(mode, "mode");
        int iMatch = m99375j().match(uri);
        if (iMatch == 1) {
            FilesManager filesManagerMo99381d = m99374i().mo99381d();
            String lastPathSegment = uri.getLastPathSegment();
            Intrinsics.m151741g(lastPathSegment);
            File fileM101115k = filesManagerMo99381d.m101115k(lastPathSegment);
            if (fileM101115k.exists()) {
                ParcelFileDescriptor parcelFileDescriptorOpen = ParcelFileDescriptor.open(fileM101115k, DriveFile.MODE_READ_WRITE);
                Intrinsics.m151743i(parcelFileDescriptorOpen, "open(...)");
                return parcelFileDescriptorOpen;
            }
        } else if (iMatch == 2) {
            File file = new File(m99374i().mo99381d().getDirectoriesManager().m101097o(), "default_image_id.png");
            if (!file.exists()) {
                try {
                    Context context = getContext();
                    Intrinsics.m151741g(context);
                    Drawable drawableM875b = AppCompatResources.m875b(context, com.kursx.smartbook.res.R.drawable.f114258r);
                    if (drawableM875b != null) {
                        Files.f118226a.m108815h(DrawableKt.m27212b(drawableM875b, 0, 0, null, 7, null), file);
                    }
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
            }
            if (file.exists()) {
                ParcelFileDescriptor parcelFileDescriptorOpen2 = ParcelFileDescriptor.open(file, DriveFile.MODE_READ_WRITE);
                Intrinsics.m151743i(parcelFileDescriptorOpen2, "open(...)");
                return parcelFileDescriptorOpen2;
            }
        }
        throw new FileNotFoundException("File not found for uri: " + uri);
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {
        Intrinsics.m151744j(uri, "uri");
        if (m99375j().match(uri) == 0) {
            MatrixCursor matrixCursor = new MatrixCursor(new String[]{"bookId", "language", "bookName", "author", "coverImageUrl", "deeplink", "readProgress", "lastReadTime"});
            BuildersKt__BuildersKt.m158290b(null, new ContentProvider$query$1$1(this, matrixCursor, null), 1, null);
            return matrixCursor;
        }
        MatrixCursor matrixCursor2 = new MatrixCursor(new String[]{"version"});
        matrixCursor2.addRow(new String[]{String.valueOf(m99376k())});
        return matrixCursor2;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues values, String selection, String[] selectionArgs) {
        Intrinsics.m151744j(uri, "uri");
        return 0;
    }
}
