package com.kursx.smartbook.shared;

import android.os.Environment;
import com.json.C14170v8;
import com.kursx.smartbook.common.FileExtension;
import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.prefs.KeyValue;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes12.dex */
@Singleton
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0005\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u001dB\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, m150671d2 = {"Lcom/kursx/smartbook/shared/FileSystemStateManager;", "", "Lkotlinx/coroutines/CoroutineScope;", "applicationScope", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lcom/kursx/smartbook/prefs/Preferences;)V", "", "f", "()V", "Ljava/util/ArrayList;", "Ljava/io/File;", "Lkotlin/collections/ArrayList;", "e", "()Ljava/util/ArrayList;", C14170v8.h.f104164b, "Lcom/kursx/smartbook/common/files/DirectoriesManager;", "directoriesManager", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/io/File;Lcom/kursx/smartbook/common/files/DirectoriesManager;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lkotlinx/coroutines/CoroutineScope;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/prefs/Preferences;", "", "c", "Ljava/util/List;", "startFiles", "Companion", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class FileSystemStateManager {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e */
    private static KeyValue f117315e = new KeyValue(SBKey.DIRECTORY_DOWNLOADS.f112589c, Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).getAbsolutePath());

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final CoroutineScope applicationScope;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private List startFiles;

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000e"}, m150671d2 = {"Lcom/kursx/smartbook/shared/FileSystemStateManager$Companion;", "", "<init>", "()V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/String;", "Lcom/kursx/smartbook/prefs/KeyValue;", "DIRECTORY_DOWNLOADS", "Lcom/kursx/smartbook/prefs/KeyValue;", "a", "()Lcom/kursx/smartbook/prefs/KeyValue;", "setDIRECTORY_DOWNLOADS", "(Lcom/kursx/smartbook/prefs/KeyValue;)V", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final KeyValue m108288a() {
            return FileSystemStateManager.f117315e;
        }

        /* JADX INFO: renamed from: b */
        public final String m108289b() {
            return LanguageSpinnerAdapter.INSTANCE.m108332w() + FirebaseRemoteConfig.INSTANCE.m108301a();
        }
    }

    public FileSystemStateManager(CoroutineScope applicationScope, Preferences prefs) {
        Intrinsics.m151744j(applicationScope, "applicationScope");
        Intrinsics.m151744j(prefs, "prefs");
        this.applicationScope = applicationScope;
        this.prefs = prefs;
        this.startFiles = CollectionsKt.m151042n();
        m108287f();
    }

    /* JADX INFO: renamed from: d */
    public final Object m108285d(File file, DirectoriesManager directoriesManager, Continuation continuation) {
        return BuildersKt.m158288g(Dispatchers.m158454b(), new FileSystemStateManager$extractZip$2(file, directoriesManager, null), continuation);
    }

    /* JADX INFO: renamed from: e */
    public final ArrayList m108286e() {
        ArrayList arrayList = new ArrayList();
        File[] fileArrListFiles = new File(this.prefs.m104946g(f117315e)).listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        for (File file : fileArrListFiles) {
            Iterator it = this.startFiles.iterator();
            do {
                if (!it.hasNext()) {
                    String name = file.getName();
                    Intrinsics.m151743i(name, "getName(...)");
                    if (!StringExtensionsKt.m108763b(name, FileExtension.SB, FileExtension.SB2, FileExtension.FB2, FileExtension.EPUB, FileExtension.TXT, FileExtension.ZIP, FileExtension.TTF)) {
                        break;
                    }
                    arrayList.add(file);
                    break;
                }
            } while (!Intrinsics.m151739e(((File) it.next()).getName(), file.getName()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public final void m108287f() {
        BuildersKt__Builders_commonKt.m158294d(this.applicationScope, Dispatchers.m158454b(), null, new FileSystemStateManager$rememberFilesState$1(this, null), 2, null);
    }
}
