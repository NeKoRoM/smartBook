package com.kursx.smartbook.reader.provider.translation;

import android.content.Context;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.kursx.smartbook.common.ContextExtensionsKt;
import com.kursx.smartbook.common.FileExtension;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.reader.ImageActivity;
import com.kursx.smartbook.shared.FileSystemStateManager;
import com.kursx.smartbook.shared.LanguageSpinnerAdapter;
import com.kursx.smartbook.shared.Util;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.File;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Formatter;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u0015\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR)\u0010 \u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n0\u001c8\u0006¢\u0006\f\n\u0004\b\f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010-\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010)\u001a\u0004\b\"\u0010*\"\u0004\b+\u0010,R$\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010.R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00105\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010)¨\u00066"}, m150671d2 = {"Lcom/kursx/smartbook/reader/provider/translation/XmlOfflineTranslator;", "", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "Lcom/kursx/smartbook/common/files/FilesManager;", "filesManager", "Landroid/content/Context;", "context", "<init>", "(Lcom/kursx/smartbook/db/table/BookEntity;Lcom/kursx/smartbook/common/files/FilesManager;Landroid/content/Context;)V", "", "", "c", "()Ljava/util/Map;", "text", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Ljava/lang/String;", "", "hash", "a", "([B)Ljava/lang/String;", "f", "Lcom/kursx/smartbook/db/table/BookEntity;", "getBookEntity", "()Lcom/kursx/smartbook/db/table/BookEntity;", "Lcom/kursx/smartbook/common/files/FilesManager;", "getFilesManager", "()Lcom/kursx/smartbook/common/files/FilesManager;", "Lcom/google/gson/reflect/TypeToken;", "Lcom/google/gson/reflect/TypeToken;", "getTypeToken", "()Lcom/google/gson/reflect/TypeToken;", "typeToken", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "e", "()Z", "setUseOffline", "(Z)V", "isUseOffline", "Ljava/lang/String;", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "type", "Ljava/util/Map;", "currentTranslatingFile", "Ljava/io/File;", "g", "Ljava/io/File;", "header", "h", "nameId", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class XmlOfflineTranslator {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final BookEntity bookEntity;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final FilesManager filesManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final TypeToken typeToken;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean isUseOffline;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private String type;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private Map currentTranslatingFile;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private File header;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final String nameId;

    public XmlOfflineTranslator(BookEntity bookEntity, FilesManager filesManager, Context context) {
        Intrinsics.m151744j(bookEntity, "bookEntity");
        Intrinsics.m151744j(filesManager, "filesManager");
        Intrinsics.m151744j(context, "context");
        this.bookEntity = bookEntity;
        this.filesManager = filesManager;
        this.typeToken = new TypeToken<Map<String, ? extends String>>() { // from class: com.kursx.smartbook.reader.provider.translation.XmlOfflineTranslator$typeToken$1
        };
        String strM101713r = bookEntity.m101713r();
        this.nameId = strM101713r;
        if (StringExtensionsKt.m108764c(bookEntity.getFilename(), FileExtension.FB2.getValue(), FileExtension.EPUB.getValue())) {
            File file = new File(filesManager.getDirectoriesManager().m101088c(strM101713r, "pt"), "header.pt");
            this.header = file;
            Intrinsics.m151741g(file);
            if (file.exists()) {
                this.isUseOffline = true;
                Map mapM105878c = m105878c();
                String str = (String) mapM105878c.get("version");
                if (Float.parseFloat(str == null ? "2.1" : str) > Float.parseFloat(ContextExtensionsKt.m101036h(context))) {
                    this.isUseOffline = false;
                }
                String str2 = (String) mapM105878c.get("type");
                this.type = str2 == null ? "apt" : str2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private final String m105876a(byte[] hash) {
        Formatter formatter = new Formatter();
        for (byte b3 : hash) {
            formatter.format("%02x", Byte.valueOf(b3));
        }
        String string = formatter.toString();
        Intrinsics.m151743i(string, "toString(...)");
        formatter.close();
        return string;
    }

    /* JADX INFO: renamed from: b */
    private final String m105877b(String text) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1);
            messageDigest.reset();
            byte[] bytes = text.getBytes(Charsets.UTF_8);
            Intrinsics.m151743i(bytes, "getBytes(...)");
            messageDigest.update(bytes);
            byte[] bArrDigest = messageDigest.digest();
            Intrinsics.m151743i(bArrDigest, "digest(...)");
            return m105876a(bArrDigest);
        } catch (NoSuchAlgorithmException e3) {
            e3.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: c */
    private final Map m105878c() {
        Gson gson = new Gson();
        FilesManager filesManager = this.filesManager;
        File file = this.header;
        Intrinsics.m151741g(file);
        Object objM87083n = gson.m87083n(filesManager.m101114i(file, this.bookEntity.getEncoding()), this.typeToken.m87432d());
        Intrinsics.m151743i(objM87083n, "fromJson(...)");
        return (Map) objM87083n;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getIsUseOffline() {
        return this.isUseOffline;
    }

    /* JADX INFO: renamed from: f */
    public final String m105881f(String text) {
        String str;
        String str2;
        Intrinsics.m151744j(text, "text");
        String strSubstring = m105877b(FileSystemStateManager.INSTANCE.m108289b() + LanguageSpinnerAdapter.INSTANCE.m108332w() + Util.f118038a.m108589d() + "cr" + ImageActivity.INSTANCE.m105041a() + text).substring(0, 10);
        Intrinsics.m151743i(strSubstring, "substring(...)");
        if (this.currentTranslatingFile == null && (str2 = (String) m105878c().get(strSubstring)) != null) {
            this.currentTranslatingFile = (Map) new Gson().m87083n(this.filesManager.m101114i(new File(this.filesManager.getDirectoriesManager().m101088c(this.nameId, "pt"), str2 + ".pt"), this.bookEntity.getEncoding()), this.typeToken.m87432d());
        }
        Map map = this.currentTranslatingFile;
        if (map == null || (str = (String) map.get(strSubstring)) == null || Intrinsics.m151739e(str, ".")) {
            return null;
        }
        return str;
    }
}
