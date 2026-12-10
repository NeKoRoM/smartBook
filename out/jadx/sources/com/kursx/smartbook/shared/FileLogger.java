package com.kursx.smartbook.shared;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.json.C14170v8;
import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.text.ParseException;
import java.util.Arrays;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.p400io.FilesKt;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u000f\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000f\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0015\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0017R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m150671d2 = {"Lcom/kursx/smartbook/shared/FileLogger;", "", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Lcom/kursx/smartbook/common/files/DirectoriesManager;", "directoriesManager", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lcom/kursx/smartbook/common/files/DirectoriesManager;)V", "", "log", "Ljava/io/File;", C14170v8.h.f104164b, "", "c", "(Ljava/lang/String;Ljava/io/File;)V", "e", "info", "data", "a", "(Ljava/lang/String;Ljava/lang/String;)V", "tag", PglCryptUtils.KEY_MESSAGE, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlinx/coroutines/CoroutineScope;", "Ljava/io/File;", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class FileLogger {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final CoroutineScope coroutineScope;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private File file;

    public FileLogger(CoroutineScope coroutineScope, DirectoriesManager directoriesManager) throws ParseException {
        Intrinsics.m151744j(coroutineScope, "coroutineScope");
        Intrinsics.m151744j(directoriesManager, "directoriesManager");
        this.coroutineScope = coroutineScope;
        try {
            DateTime dateTime = DateTime.f117260a;
            String strM108212m = dateTime.m108212m();
            File file = new File(directoriesManager.m101092j(), "logs");
            file.mkdirs();
            File[] fileArrListFiles = file.listFiles();
            fileArrListFiles = fileArrListFiles == null ? new File[0] : fileArrListFiles;
            int length = fileArrListFiles.length;
            if (length == 1) {
                File file2 = fileArrListFiles[0];
                Intrinsics.m151743i(file2, "get(...)");
                Date dateM108210k = dateTime.m108210k(FilesKt.m151511q(file2));
                Intrinsics.m151743i(dateM108210k, "parse(...)");
                if (ExtensionsKt.m108729a(dateM108210k, new Date()) <= 30) {
                    this.file = new File(file, fileArrListFiles[0].getName());
                    return;
                }
                File file3 = new File(file, strM108212m + ".txt");
                this.file = file3;
                Intrinsics.m151741g(file3);
                file3.createNewFile();
                return;
            }
            if (length != 2) {
                File file4 = new File(file, strM108212m + ".txt");
                this.file = file4;
                Intrinsics.m151741g(file4);
                file4.createNewFile();
                return;
            }
            File file5 = fileArrListFiles[0];
            Intrinsics.m151743i(file5, "get(...)");
            Date dateM108210k2 = dateTime.m108210k(FilesKt.m151511q(file5));
            Intrinsics.m151743i(dateM108210k2, "parse(...)");
            File file6 = fileArrListFiles[1];
            Intrinsics.m151743i(file6, "get(...)");
            Date dateM108210k3 = dateTime.m108210k(FilesKt.m151511q(file6));
            Intrinsics.m151743i(dateM108210k3, "parse(...)");
            boolean zAfter = dateM108210k2.after(dateM108210k3);
            dateM108210k2 = zAfter ? dateM108210k2 : dateM108210k3;
            int i3 = !zAfter ? 1 : 0;
            if (ExtensionsKt.m108729a(dateM108210k2, new Date()) <= 30) {
                this.file = new File(file, fileArrListFiles[i3].getName());
                return;
            }
            new File(file, fileArrListFiles[zAfter ? 1 : 0].getName()).delete();
            File file7 = new File(file, strM108212m + ".txt");
            this.file = file7;
            Intrinsics.m151741g(file7);
            file7.createNewFile();
        } catch (IOException e3) {
            LoggerKt.m108356c(e3, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m108276c(String log, File file) {
        BuildersKt__Builders_commonKt.m158294d(this.coroutineScope, Dispatchers.m158454b(), null, new FileLogger$write$1(this, log, file, null), 2, null);
    }

    /* JADX INFO: renamed from: d */
    static /* synthetic */ void m108277d(FileLogger fileLogger, String str, File file, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            file = fileLogger.file;
        }
        fileLogger.m108276c(str, file);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m108278f(FileLogger fileLogger, String str, File file, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            file = fileLogger.file;
        }
        fileLogger.m108281e(str, file);
    }

    /* JADX INFO: renamed from: a */
    public final void m108279a(String info, String data) {
        Intrinsics.m151744j(data, "data");
        m108280b(info, data);
    }

    /* JADX INFO: renamed from: b */
    public final void m108280b(String tag, String message) {
        Intrinsics.m151744j(message, "message");
        StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
        String str = String.format("%-25s | ", Arrays.copyOf(new Object[]{tag}, 1));
        Intrinsics.m151743i(str, "format(...)");
        m108277d(this, str + message, null, 2, null);
    }

    /* JADX INFO: renamed from: e */
    public final void m108281e(String log, File file) {
        Intrinsics.m151744j(log, "log");
        try {
            Intrinsics.m151741g(file);
            if (!file.exists() && !file.createNewFile()) {
                return;
            }
            String str = DateTime.f117260a.m108207g().format(new Date()) + " : " + log + "\n";
            FileChannel channel = new RandomAccessFile(file, "rw").getChannel();
            channel.position(channel.size());
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            Intrinsics.m151743i(bytes, "getBytes(...)");
            channel.write(ByteBuffer.wrap(bytes));
            channel.close();
        } catch (IOException e3) {
            e3.printStackTrace();
        } catch (NullPointerException e4) {
            e4.printStackTrace();
        }
    }
}
