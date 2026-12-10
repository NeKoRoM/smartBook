package androidx.core.provider;

import android.content.ContentResolver;
import android.net.Uri;
import android.provider.DocumentsContract;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.io.FileNotFoundException;

/* JADX INFO: loaded from: classes10.dex */
public final class DocumentsContractCompat {

    /* JADX INFO: loaded from: classes.dex */
    public static final class DocumentCompat {
    }

    /* JADX INFO: loaded from: classes.dex */
    @RequiresApi
    private static class DocumentsContractApi21Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static Uri m27493a(String str, String str2) {
            return DocumentsContract.buildChildDocumentsUri(str, str2);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static Uri m27494b(Uri uri, String str) {
            return DocumentsContract.buildChildDocumentsUriUsingTree(uri, str);
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static Uri m27495c(Uri uri, String str) {
            return DocumentsContract.buildDocumentUriUsingTree(uri, str);
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        public static Uri m27496d(String str, String str2) {
            return DocumentsContract.buildTreeDocumentUri(str, str2);
        }

        @DoNotInline
        /* JADX INFO: renamed from: e */
        static Uri m27497e(ContentResolver contentResolver, Uri uri, String str, String str2) throws FileNotFoundException {
            return DocumentsContract.createDocument(contentResolver, uri, str, str2);
        }

        @DoNotInline
        /* JADX INFO: renamed from: f */
        static String m27498f(Uri uri) {
            return DocumentsContract.getTreeDocumentId(uri);
        }

        @DoNotInline
        /* JADX INFO: renamed from: g */
        static Uri m27499g(@NonNull ContentResolver contentResolver, @NonNull Uri uri, @NonNull String str) throws FileNotFoundException {
            return DocumentsContract.renameDocument(contentResolver, uri, str);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @RequiresApi
    private static class DocumentsContractApi24Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static boolean m27500a(@NonNull Uri uri) {
            return DocumentsContract.isTreeUri(uri);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static boolean m27501b(ContentResolver contentResolver, Uri uri, Uri uri2) throws FileNotFoundException {
            return DocumentsContract.removeDocument(contentResolver, uri, uri2);
        }
    }
}
