package com.kursx.smartbook.files;

import com.json.C14170v8;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.File;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0012\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001eB1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0016\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u0015\u0010\u001cR\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0011\u001a\u0004\b\u0010\u0010\u0013¨\u0006\u001f"}, m150671d2 = {"Lcom/kursx/smartbook/files/FileItem;", "", "", "name", "date", "path", "Lcom/kursx/smartbook/files/FileItem$Type;", "type", "Ljava/io/File;", C14170v8.h.f104164b, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/kursx/smartbook/files/FileItem$Type;Ljava/io/File;)V", "other", "", "a", "(Lcom/kursx/smartbook/files/FileItem;)I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "e", "()Ljava/lang/String;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "g", "f", "Lcom/kursx/smartbook/files/FileItem$Type;", "h", "()Lcom/kursx/smartbook/files/FileItem$Type;", "Ljava/io/File;", "()Ljava/io/File;", "data", "Type", "files_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class FileItem implements Comparable<FileItem> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String name;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final String date;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final String path;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Type type;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final File file;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final String data;

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m150671d2 = {"Lcom/kursx/smartbook/files/FileItem$Type;", "", "<init>", "(Ljava/lang/String;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "files_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public enum Type {
        UP,
        DIR,
        FILE;


        /* JADX INFO: renamed from: g */
        private static final /* synthetic */ EnumEntries f109583g = EnumEntriesKt.m151454a(m102920a());
    }

    public FileItem(String name, String date, String path, Type type, File file) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(date, "date");
        Intrinsics.m151744j(path, "path");
        Intrinsics.m151744j(type, "type");
        this.name = name;
        this.date = date;
        this.path = path;
        this.type = type;
        this.file = file;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(FileItem other) {
        Intrinsics.m151744j(other, "other");
        return StringExtensionsKt.m108765d(this.name).compareTo(StringExtensionsKt.m108765d(other.name));
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final File getFile() {
        return this.file;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Type getType() {
        return this.type;
    }
}
