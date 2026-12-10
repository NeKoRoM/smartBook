package com.google.mlkit.p202nl.translate.internal;

import android.app.DownloadManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import androidx.core.content.ContextCompat;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.mlkit_translate.zzas;
import com.google.android.gms.internal.mlkit_translate.zzat;
import com.google.android.gms.internal.mlkit_translate.zze;
import com.google.android.gms.internal.mlkit_translate.zzop;
import com.google.android.gms.internal.mlkit_translate.zzov;
import com.google.android.gms.internal.mlkit_translate.zzq;
import com.google.android.gms.internal.mlkit_translate.zzt;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.model.DownloadConditions;
import com.google.mlkit.common.model.RemoteModel;
import com.google.mlkit.common.sdkinternal.MLTaskExecutor;
import com.google.mlkit.common.sdkinternal.ModelInfo;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;
import com.google.mlkit.common.sdkinternal.model.ModelFileHelper;
import com.google.mlkit.common.sdkinternal.model.RemoteModelFileManager;
import com.google.mlkit.p202nl.translate.TranslateRemoteModel;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import java.util.zip.ZipInputStream;
import okio.Segment;

/* JADX INFO: loaded from: classes2.dex */
@WorkerThread
public final class zzh {

    /* JADX INFO: renamed from: n */
    private static final GmsLogger f93598n = new GmsLogger("TranslateDLManager", "");

    /* JADX INFO: renamed from: a */
    private final Context f93599a;

    /* JADX INFO: renamed from: b */
    private final RemoteModelFileManager f93600b;

    /* JADX INFO: renamed from: c */
    private final TranslateRemoteModel f93601c;

    /* JADX INFO: renamed from: d */
    private final zzs f93602d;

    /* JADX INFO: renamed from: e */
    private final zzt f93603e;

    /* JADX INFO: renamed from: f */
    private final DownloadManager f93604f;

    /* JADX INFO: renamed from: g */
    private final ModelFileHelper f93605g;

    /* JADX INFO: renamed from: h */
    private final SharedPrefManager f93606h;

    /* JADX INFO: renamed from: i */
    private final SharedPreferences f93607i;

    /* JADX INFO: renamed from: j */
    private TaskCompletionSource f93608j;

    /* JADX INFO: renamed from: k */
    private List f93609k;

    /* JADX INFO: renamed from: l */
    private DownloadConditions f93610l;

    /* JADX INFO: renamed from: m */
    private BroadcastReceiver f93611m;

    zzh(Context context, RemoteModelFileManager remoteModelFileManager, TranslateRemoteModel translateRemoteModel, zzae zzaeVar, zzs zzsVar, zzt zztVar, DownloadManager downloadManager, ModelFileHelper modelFileHelper, SharedPrefManager sharedPrefManager, zzb zzbVar) {
        this.f93599a = context;
        this.f93600b = remoteModelFileManager;
        this.f93601c = translateRemoteModel;
        this.f93602d = zzsVar;
        this.f93603e = zztVar;
        if (downloadManager == null) {
            f93598n.m74616d("TranslateDLManager", "Download manager service is not available in the service.");
        }
        this.f93604f = downloadManager;
        this.f93605g = modelFileHelper;
        this.f93606h = sharedPrefManager;
        this.f93607i = context.getSharedPreferences("com.google.mlkit.translate.download_manager", 0);
        this.f93608j = new TaskCompletionSource();
    }

    /* JADX INFO: renamed from: k */
    private final int m87929k() {
        List list = this.f93609k;
        if (list != null && !list.isEmpty()) {
            List list2 = (List) Preconditions.checkNotNull(this.f93609k);
            String string = this.f93607i.getString("last_uri_for_".concat(String.valueOf(((ModelInfo) list2.get(0)).m87758a())), null);
            if (string != null) {
                int i3 = 0;
                while (i3 < list2.size()) {
                    int i4 = i3 + 1;
                    if (string.equals(((ModelInfo) list2.get(i3)).m87761d().toString())) {
                        return i4;
                    }
                    i3 = i4;
                }
                f93598n.m74618e("TranslateDLManager", "Stored LAST_URI_ATTEMPTED was not found in ModelInfo");
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: l */
    private final Task m87930l() {
        Preconditions.checkState(this.f93610l != null);
        int iM87929k = m87929k();
        List list = this.f93609k;
        if (list == null || iM87929k >= list.size()) {
            return Tasks.forResult(zze.zzb());
        }
        ModelInfo modelInfo = (ModelInfo) this.f93609k.get(iM87929k);
        try {
            Preconditions.checkState(this.f93610l != null);
            DownloadConditions downloadConditions = (DownloadConditions) Preconditions.checkNotNull(this.f93610l);
            String strM87935e = m87935e();
            DownloadManager.Request request = null;
            if (strM87935e == null || !strM87935e.equals(modelInfo.m87758a()) || m87933c() == null) {
                GmsLogger gmsLogger = f93598n;
                gmsLogger.m74616d("TranslateDLManager", "Need to download a new model.");
                boolean zM87939i = m87939i(this.f93601c, modelInfo.m87758a());
                m87938h();
                DownloadManager.Request request2 = new DownloadManager.Request(modelInfo.m87761d());
                if (!m87940j() || zM87939i) {
                    if (Build.VERSION.SDK_INT >= 24) {
                        request2.setRequiresCharging(downloadConditions.m87721a());
                    }
                    if (downloadConditions.m87722b()) {
                        request2.setAllowedNetworkTypes(2);
                    }
                    request2.addRequestHeader("User-Agent", "TRANSLATE_OPM5_TEST_1");
                    request = request2;
                } else {
                    gmsLogger.m74616d("TranslateDLManager", "Remote model hash is simliar to local model. Skipping download.");
                }
            } else {
                f93598n.m74616d("TranslateDLManager", "New model is already in downloading, do nothing.");
            }
            if (request == null && m87934d() == null) {
                return Tasks.forResult(zze.zzb());
            }
            if (request != null) {
                Preconditions.checkHandlerThread(MLTaskExecutor.m87742b().m87745a());
                DownloadManager downloadManager = this.f93604f;
                if (downloadManager == null) {
                    this.f93602d.m87960l();
                } else {
                    long jEnqueue = downloadManager.enqueue(request);
                    f93598n.m74616d("TranslateDLManager", "Schedule a new downloading task: " + jEnqueue);
                    this.f93606h.m87787l(jEnqueue, modelInfo);
                    this.f93607i.edit().putString("last_uri_for_".concat(String.valueOf(modelInfo.m87758a())), modelInfo.m87761d().toString()).commit();
                }
            }
            Integer numM87933c = m87933c();
            if (numM87933c == null || !(numM87933c.intValue() == 4 || numM87933c.intValue() == 1 || numM87933c.intValue() == 2)) {
                MLTaskExecutor.m87742b().m87745a().post(new Runnable() { // from class: com.google.mlkit.nl.translate.internal.zzd
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f93589b.m87937g();
                    }
                });
            } else if (this.f93611m == null) {
                zzf zzfVar = new zzf(this, this);
                this.f93611m = zzfVar;
                ContextCompat.registerReceiver(this.f93599a, zzfVar, new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"), 2);
            }
            return this.f93608j.getTask();
        } catch (MlKitException e3) {
            return Tasks.forException(e3);
        }
    }

    /* JADX INFO: renamed from: a */
    final Task m87931a(DownloadConditions downloadConditions) {
        try {
            List listM87976a = this.f93603e.m87976a(this.f93599a, this.f93601c);
            ModelInfo modelInfo = (ModelInfo) listM87976a.get(0);
            boolean zM87940j = m87940j();
            if (!zM87940j) {
                this.f93606h.m87778b(this.f93601c);
            }
            boolean zM87939i = m87939i(this.f93601c, modelInfo.m87758a());
            if (zM87940j && !zM87939i) {
                listM87976a = null;
            }
            this.f93609k = listM87976a;
            if (listM87976a == null || listM87976a.isEmpty()) {
                f93598n.m74616d("TranslateDLManager", "No model updates for model: ".concat(String.valueOf(zzac.m87908b(this.f93601c.m87877f()))));
                return Tasks.forResult(zze.zzb());
            }
            this.f93608j = new TaskCompletionSource();
            this.f93610l = downloadConditions;
            return m87930l();
        } catch (MlKitException e3) {
            return Tasks.forException(e3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:140:0x0158 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:0x013e A[EDGE_INSN: B:141:0x013e->B:51:0x013e BREAK  A[LOOP:1: B:49:0x0138->B:142:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x00a4 A[Catch: all -> 0x0085, TryCatch #1 {all -> 0x0085, blocks: (B:16:0x006f, B:18:0x007e, B:29:0x00a4, B:30:0x00ab, B:32:0x00bc, B:33:0x00c3, B:34:0x00ed, B:66:0x0168, B:68:0x0171, B:70:0x017c, B:72:0x017f, B:74:0x0187, B:76:0x018d, B:78:0x0190, B:80:0x01a1, B:81:0x01a3, B:82:0x01aa, B:85:0x01ad, B:87:0x01b3, B:91:0x01dc, B:92:0x01e3, B:93:0x01e4, B:94:0x01eb, B:95:0x01ec, B:96:0x01f3, B:97:0x01f4, B:98:0x01fb, B:99:0x01fc, B:100:0x0203, B:106:0x020d, B:105:0x020a, B:107:0x020e, B:108:0x0221, B:22:0x0088, B:25:0x008f, B:27:0x009a), top: B:130:0x006f, inners: #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00ab A[Catch: all -> 0x0085, TryCatch #1 {all -> 0x0085, blocks: (B:16:0x006f, B:18:0x007e, B:29:0x00a4, B:30:0x00ab, B:32:0x00bc, B:33:0x00c3, B:34:0x00ed, B:66:0x0168, B:68:0x0171, B:70:0x017c, B:72:0x017f, B:74:0x0187, B:76:0x018d, B:78:0x0190, B:80:0x01a1, B:81:0x01a3, B:82:0x01aa, B:85:0x01ad, B:87:0x01b3, B:91:0x01dc, B:92:0x01e3, B:93:0x01e4, B:94:0x01eb, B:95:0x01ec, B:96:0x01f3, B:97:0x01f4, B:98:0x01fb, B:99:0x01fc, B:100:0x0203, B:106:0x020d, B:105:0x020a, B:107:0x020e, B:108:0x0221, B:22:0x0088, B:25:0x008f, B:27:0x009a), top: B:130:0x006f, inners: #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00bc A[Catch: all -> 0x0085, TryCatch #1 {all -> 0x0085, blocks: (B:16:0x006f, B:18:0x007e, B:29:0x00a4, B:30:0x00ab, B:32:0x00bc, B:33:0x00c3, B:34:0x00ed, B:66:0x0168, B:68:0x0171, B:70:0x017c, B:72:0x017f, B:74:0x0187, B:76:0x018d, B:78:0x0190, B:80:0x01a1, B:81:0x01a3, B:82:0x01aa, B:85:0x01ad, B:87:0x01b3, B:91:0x01dc, B:92:0x01e3, B:93:0x01e4, B:94:0x01eb, B:95:0x01ec, B:96:0x01f3, B:97:0x01f4, B:98:0x01fb, B:99:0x01fc, B:100:0x0203, B:106:0x020d, B:105:0x020a, B:107:0x020e, B:108:0x0221, B:22:0x0088, B:25:0x008f, B:27:0x009a), top: B:130:0x006f, inners: #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00c3 A[Catch: all -> 0x0085, TRY_LEAVE, TryCatch #1 {all -> 0x0085, blocks: (B:16:0x006f, B:18:0x007e, B:29:0x00a4, B:30:0x00ab, B:32:0x00bc, B:33:0x00c3, B:34:0x00ed, B:66:0x0168, B:68:0x0171, B:70:0x017c, B:72:0x017f, B:74:0x0187, B:76:0x018d, B:78:0x0190, B:80:0x01a1, B:81:0x01a3, B:82:0x01aa, B:85:0x01ad, B:87:0x01b3, B:91:0x01dc, B:92:0x01e3, B:93:0x01e4, B:94:0x01eb, B:95:0x01ec, B:96:0x01f3, B:97:0x01f4, B:98:0x01fb, B:99:0x01fc, B:100:0x0203, B:106:0x020d, B:105:0x020a, B:107:0x020e, B:108:0x0221, B:22:0x0088, B:25:0x008f, B:27:0x009a), top: B:130:0x006f, inners: #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0101 A[Catch: all -> 0x0129, TryCatch #3 {all -> 0x0129, blocks: (B:35:0x00fb, B:37:0x0101, B:52:0x0141, B:40:0x0108, B:42:0x011f, B:44:0x0125, B:47:0x012d, B:51:0x013e, B:63:0x0157, B:62:0x0154, B:64:0x0158, B:65:0x0167, B:58:0x014e, B:48:0x0132, B:49:0x0138, B:54:0x0148), top: B:133:0x00fb, inners: #0, #4 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0107  */
    /* JADX WARN: Code duplicated, block: B:40:0x0108 A[Catch: all -> 0x0129, TryCatch #3 {all -> 0x0129, blocks: (B:35:0x00fb, B:37:0x0101, B:52:0x0141, B:40:0x0108, B:42:0x011f, B:44:0x0125, B:47:0x012d, B:51:0x013e, B:63:0x0157, B:62:0x0154, B:64:0x0158, B:65:0x0167, B:58:0x014e, B:48:0x0132, B:49:0x0138, B:54:0x0148), top: B:133:0x00fb, inners: #0, #4 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x011f A[Catch: all -> 0x0129, TryCatch #3 {all -> 0x0129, blocks: (B:35:0x00fb, B:37:0x0101, B:52:0x0141, B:40:0x0108, B:42:0x011f, B:44:0x0125, B:47:0x012d, B:51:0x013e, B:63:0x0157, B:62:0x0154, B:64:0x0158, B:65:0x0167, B:58:0x014e, B:48:0x0132, B:49:0x0138, B:54:0x0148), top: B:133:0x00fb, inners: #0, #4 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0125 A[Catch: all -> 0x0129, TryCatch #3 {all -> 0x0129, blocks: (B:35:0x00fb, B:37:0x0101, B:52:0x0141, B:40:0x0108, B:42:0x011f, B:44:0x0125, B:47:0x012d, B:51:0x013e, B:63:0x0157, B:62:0x0154, B:64:0x0158, B:65:0x0167, B:58:0x014e, B:48:0x0132, B:49:0x0138, B:54:0x0148), top: B:133:0x00fb, inners: #0, #4 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0148 A[Catch: all -> 0x014c, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x014c, blocks: (B:48:0x0132, B:49:0x0138, B:54:0x0148), top: B:134:0x0132, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0171 A[Catch: all -> 0x0085, IOException -> 0x01ab, TryCatch #6 {IOException -> 0x01ab, blocks: (B:34:0x00ed, B:66:0x0168, B:68:0x0171, B:70:0x017c, B:72:0x017f, B:74:0x0187, B:76:0x018d, B:78:0x0190, B:80:0x01a1, B:81:0x01a3, B:82:0x01aa, B:85:0x01ad, B:91:0x01dc, B:92:0x01e3, B:93:0x01e4, B:94:0x01eb, B:95:0x01ec, B:96:0x01f3, B:97:0x01f4, B:98:0x01fb, B:99:0x01fc, B:100:0x0203, B:106:0x020d, B:105:0x020a), top: B:138:0x00ed, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x01fc A[Catch: all -> 0x0085, IOException -> 0x01ab, TryCatch #6 {IOException -> 0x01ab, blocks: (B:34:0x00ed, B:66:0x0168, B:68:0x0171, B:70:0x017c, B:72:0x017f, B:74:0x0187, B:76:0x018d, B:78:0x0190, B:80:0x01a1, B:81:0x01a3, B:82:0x01aa, B:85:0x01ad, B:91:0x01dc, B:92:0x01e3, B:93:0x01e4, B:94:0x01eb, B:95:0x01ec, B:96:0x01f3, B:97:0x01f4, B:98:0x01fb, B:99:0x01fc, B:100:0x0203, B:106:0x020d, B:105:0x020a), top: B:138:0x00ed, outer: #1 }] */
    /* JADX INFO: renamed from: b */
    final File m87932b() throws MlKitException {
        Cursor cursorQuery;
        int columnIndex;
        ParcelFileDescriptor parcelFileDescriptorOpenDownloadedFile;
        File fileM87848b;
        final String str;
        File fileZza;
        ZipInputStream zipInputStream;
        ZipEntry nextEntry;
        File[] fileArrListFiles;
        String name;
        File file;
        File parentFile;
        FileOutputStream fileOutputStream;
        byte[] bArr;
        int i3;
        Preconditions.checkHandlerThread(MLTaskExecutor.m87742b().m87745a());
        Long lM87934d = m87934d();
        String strM87935e = m87935e();
        File file2 = null;
        if (lM87934d == null || strM87935e == null) {
            f93598n.m74616d("TranslateDLManager", "No new model is downloading.");
            m87938h();
            return null;
        }
        Integer numM87933c = m87933c();
        if (numM87933c == null) {
            m87938h();
            this.f93608j.setException(new MlKitException("No download", 13));
            return null;
        }
        GmsLogger gmsLogger = f93598n;
        gmsLogger.m74616d("TranslateDLManager", "Download Status code: ".concat(numM87933c.toString()));
        if (numM87933c.intValue() != 8) {
            if (numM87933c.intValue() == 16) {
                DownloadManager downloadManager = this.f93604f;
                int i4 = (downloadManager == null || (cursorQuery = downloadManager.query(new DownloadManager.Query().setFilterById(lM87934d.longValue()))) == null || !cursorQuery.moveToFirst() || (columnIndex = cursorQuery.getColumnIndex("reason")) == -1) ? 0 : cursorQuery.getInt(columnIndex);
                this.f93602d.m87952d(this.f93601c, true, i4);
                m87938h();
                this.f93608j.setException(new MlKitException(String.format(Locale.US, "Downloading error %d", Integer.valueOf(i4)), 13));
            }
            return null;
        }
        BroadcastReceiver broadcastReceiver = this.f93611m;
        if (broadcastReceiver != null) {
            this.f93599a.unregisterReceiver(broadcastReceiver);
            this.f93611m = null;
        }
        gmsLogger.m74616d("TranslateDLManager", "Model downloaded successfully");
        this.f93602d.m87951c(this.f93601c, zzop.NO_ERROR, true, ModelType.TRANSLATE, zzov.SUCCEEDED);
        try {
            Preconditions.checkHandlerThread(MLTaskExecutor.m87742b().m87745a());
            if (this.f93604f != null) {
                Long lM87934d2 = m87934d();
                if (lM87934d2 != null) {
                    try {
                        parcelFileDescriptorOpenDownloadedFile = this.f93604f.openDownloadedFile(lM87934d2.longValue());
                    } catch (FileNotFoundException unused) {
                        f93598n.m74618e("TranslateDLManager", "Downloaded file is not found");
                        parcelFileDescriptorOpenDownloadedFile = null;
                    }
                }
                if (parcelFileDescriptorOpenDownloadedFile == null) {
                    this.f93602d.m87971w();
                } else {
                    f93598n.m74616d("TranslateDLManager", "moving downloaded model from external storage to private folder.");
                    fileM87848b = this.f93600b.m87848b(parcelFileDescriptorOpenDownloadedFile, strM87935e, this.f93601c);
                    if (fileM87848b != null) {
                        this.f93602d.m87970v();
                    } else {
                        Preconditions.checkHandlerThread(MLTaskExecutor.m87742b().m87745a());
                        String strM87908b = zzac.m87908b(this.f93601c.m87877f());
                        File fileM87847a = this.f93600b.m87847a(false);
                        str = String.format("dict.%1$s_%2$s", strM87908b, "25");
                        try {
                            fileZza = zzat.zza();
                            zipInputStream = new ZipInputStream(new FileInputStream(fileM87848b));
                            try {
                                nextEntry = zipInputStream.getNextEntry();
                                while (nextEntry != null) {
                                    if (nextEntry.isDirectory()) {
                                        name = nextEntry.getName();
                                        file = new File(fileZza, name);
                                        if (file.getCanonicalPath().startsWith(fileZza.getCanonicalPath())) {
                                            throw new ZipException("Illegal name: ".concat(String.valueOf(name)));
                                        }
                                        parentFile = file.getParentFile();
                                        if (parentFile != null) {
                                            zzc.m87925a(parentFile);
                                        }
                                        fileOutputStream = new FileOutputStream(file);
                                        try {
                                            int i5 = zzas.zza;
                                            bArr = new byte[Segment.SIZE];
                                            while (true) {
                                                i3 = zipInputStream.read(bArr);
                                                if (i3 == -1) {
                                                    break;
                                                }
                                                fileOutputStream.write(bArr, 0, i3);
                                            }
                                            fileOutputStream.close();
                                        } catch (Throwable th) {
                                            try {
                                                fileOutputStream.close();
                                                throw th;
                                            } catch (Throwable th2) {
                                                th.addSuppressed(th2);
                                                throw th;
                                            }
                                        }
                                    }
                                    nextEntry = zipInputStream.getNextEntry();
                                }
                                zipInputStream.close();
                                if (fileM87848b.delete()) {
                                    throw new IOException("Zip file could not be deleted.");
                                }
                                fileArrListFiles = fileZza.listFiles(new FilenameFilter() { // from class: com.google.mlkit.nl.translate.internal.zza
                                    @Override // java.io.FilenameFilter
                                    public final boolean accept(File file3, String str2) {
                                        return str2.equals(str);
                                    }
                                });
                                if (fileArrListFiles != null || fileArrListFiles.length != 1) {
                                    throw new IOException("Unexpected behavior for inZipFolder inside the zip archive.");
                                }
                                File file3 = fileArrListFiles[0];
                                File[] fileArrListFiles2 = file3.listFiles();
                                if (fileArrListFiles2 == null) {
                                    throw new IOException("Failed to list zip content files.");
                                }
                                if (!zzc.m87927c(fileM87847a, false)) {
                                    throw new IOException("Unable to delete existing models");
                                }
                                for (File file4 : fileArrListFiles2) {
                                    if (!file4.renameTo(new File(fileM87847a, file4.getName()))) {
                                        throw new IOException("Zip content file could not be moved.");
                                    }
                                }
                                if (!file3.delete()) {
                                    throw new IOException("Unzipped folder could not be deleted.");
                                }
                                f93598n.m74616d("TranslateDLManager", "Moved the downloaded model to private folder successfully: ".concat(fileM87848b.toString()));
                                this.f93606h.m87789n(this.f93601c, strM87935e);
                                file2 = fileM87847a;
                            } catch (Throwable th3) {
                                try {
                                    zipInputStream.close();
                                    throw th3;
                                } catch (Throwable th4) {
                                    th3.addSuppressed(th4);
                                    throw th3;
                                }
                            }
                        } catch (IOException e3) {
                            f93598n.m74617d("TranslateDLManager", "Could not unzip translate model file", e3);
                            this.f93602d.m87972x();
                            throw new MlKitException("Could not unzip translate model file", 13, e3);
                        }
                    }
                }
                m87938h();
                this.f93602d.m87964p();
                this.f93608j.setResult(zze.zzc(lM87934d));
                return file2;
            }
            this.f93602d.m87960l();
            parcelFileDescriptorOpenDownloadedFile = null;
            if (parcelFileDescriptorOpenDownloadedFile == null) {
                this.f93602d.m87971w();
            } else {
                f93598n.m74616d("TranslateDLManager", "moving downloaded model from external storage to private folder.");
                fileM87848b = this.f93600b.m87848b(parcelFileDescriptorOpenDownloadedFile, strM87935e, this.f93601c);
                if (fileM87848b != null) {
                    Preconditions.checkHandlerThread(MLTaskExecutor.m87742b().m87745a());
                    String strM87908b2 = zzac.m87908b(this.f93601c.m87877f());
                    File fileM87847a2 = this.f93600b.m87847a(false);
                    str = String.format("dict.%1$s_%2$s", strM87908b2, "25");
                    fileZza = zzat.zza();
                    zipInputStream = new ZipInputStream(new FileInputStream(fileM87848b));
                    nextEntry = zipInputStream.getNextEntry();
                    while (nextEntry != null) {
                        if (nextEntry.isDirectory()) {
                            name = nextEntry.getName();
                            file = new File(fileZza, name);
                            if (file.getCanonicalPath().startsWith(fileZza.getCanonicalPath())) {
                                throw new ZipException("Illegal name: ".concat(String.valueOf(name)));
                            }
                            parentFile = file.getParentFile();
                            if (parentFile != null) {
                                zzc.m87925a(parentFile);
                            }
                            fileOutputStream = new FileOutputStream(file);
                            int i6 = zzas.zza;
                            bArr = new byte[Segment.SIZE];
                            while (true) {
                                i3 = zipInputStream.read(bArr);
                                if (i3 == -1) {
                                    break;
                                    break;
                                }
                                fileOutputStream.write(bArr, 0, i3);
                                zipInputStream.close();
                                throw th3;
                            }
                            fileOutputStream.close();
                        }
                        nextEntry = zipInputStream.getNextEntry();
                    }
                    zipInputStream.close();
                    if (fileM87848b.delete()) {
                        throw new IOException("Zip file could not be deleted.");
                    }
                    fileArrListFiles = fileZza.listFiles(new FilenameFilter() { // from class: com.google.mlkit.nl.translate.internal.zza
                        @Override // java.io.FilenameFilter
                        public final boolean accept(File file5, String str2) {
                            return str2.equals(str);
                        }
                    });
                    if (fileArrListFiles != null) {
                    }
                    throw new IOException("Unexpected behavior for inZipFolder inside the zip archive.");
                }
                this.f93602d.m87970v();
            }
            m87938h();
            this.f93602d.m87964p();
            this.f93608j.setResult(zze.zzc(lM87934d));
            return file2;
        } catch (Throwable th5) {
            m87938h();
            throw th5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0045  */
    /* JADX WARN: Code duplicated, block: B:19:0x0048 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x004a  */
    /* JADX WARN: Code duplicated, block: B:22:0x004e A[Catch: all -> 0x0042, TRY_ENTER, TryCatch #0 {all -> 0x0042, blocks: (B:11:0x002d, B:13:0x0033, B:22:0x004e, B:24:0x0056, B:28:0x006e, B:29:0x0074, B:30:0x0077, B:31:0x007d, B:32:0x0083, B:33:0x0089, B:34:0x008f, B:35:0x0095, B:36:0x009b, B:37:0x00a1, B:38:0x00a7, B:39:0x00ac, B:41:0x00b3, B:43:0x00ba, B:45:0x00c0, B:47:0x00c8), top: B:58:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0056 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:11:0x002d, B:13:0x0033, B:22:0x004e, B:24:0x0056, B:28:0x006e, B:29:0x0074, B:30:0x0077, B:31:0x007d, B:32:0x0083, B:33:0x0089, B:34:0x008f, B:35:0x0095, B:36:0x009b, B:37:0x00a1, B:38:0x00a7, B:39:0x00ac, B:41:0x00b3, B:43:0x00ba, B:45:0x00c0, B:47:0x00c8), top: B:58:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0074 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:11:0x002d, B:13:0x0033, B:22:0x004e, B:24:0x0056, B:28:0x006e, B:29:0x0074, B:30:0x0077, B:31:0x007d, B:32:0x0083, B:33:0x0089, B:34:0x008f, B:35:0x0095, B:36:0x009b, B:37:0x00a1, B:38:0x00a7, B:39:0x00ac, B:41:0x00b3, B:43:0x00ba, B:45:0x00c0, B:47:0x00c8), top: B:58:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0077 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:11:0x002d, B:13:0x0033, B:22:0x004e, B:24:0x0056, B:28:0x006e, B:29:0x0074, B:30:0x0077, B:31:0x007d, B:32:0x0083, B:33:0x0089, B:34:0x008f, B:35:0x0095, B:36:0x009b, B:37:0x00a1, B:38:0x00a7, B:39:0x00ac, B:41:0x00b3, B:43:0x00ba, B:45:0x00c0, B:47:0x00c8), top: B:58:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:31:0x007d A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:11:0x002d, B:13:0x0033, B:22:0x004e, B:24:0x0056, B:28:0x006e, B:29:0x0074, B:30:0x0077, B:31:0x007d, B:32:0x0083, B:33:0x0089, B:34:0x008f, B:35:0x0095, B:36:0x009b, B:37:0x00a1, B:38:0x00a7, B:39:0x00ac, B:41:0x00b3, B:43:0x00ba, B:45:0x00c0, B:47:0x00c8), top: B:58:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0083 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:11:0x002d, B:13:0x0033, B:22:0x004e, B:24:0x0056, B:28:0x006e, B:29:0x0074, B:30:0x0077, B:31:0x007d, B:32:0x0083, B:33:0x0089, B:34:0x008f, B:35:0x0095, B:36:0x009b, B:37:0x00a1, B:38:0x00a7, B:39:0x00ac, B:41:0x00b3, B:43:0x00ba, B:45:0x00c0, B:47:0x00c8), top: B:58:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0089 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:11:0x002d, B:13:0x0033, B:22:0x004e, B:24:0x0056, B:28:0x006e, B:29:0x0074, B:30:0x0077, B:31:0x007d, B:32:0x0083, B:33:0x0089, B:34:0x008f, B:35:0x0095, B:36:0x009b, B:37:0x00a1, B:38:0x00a7, B:39:0x00ac, B:41:0x00b3, B:43:0x00ba, B:45:0x00c0, B:47:0x00c8), top: B:58:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:34:0x008f A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:11:0x002d, B:13:0x0033, B:22:0x004e, B:24:0x0056, B:28:0x006e, B:29:0x0074, B:30:0x0077, B:31:0x007d, B:32:0x0083, B:33:0x0089, B:34:0x008f, B:35:0x0095, B:36:0x009b, B:37:0x00a1, B:38:0x00a7, B:39:0x00ac, B:41:0x00b3, B:43:0x00ba, B:45:0x00c0, B:47:0x00c8), top: B:58:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0095 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:11:0x002d, B:13:0x0033, B:22:0x004e, B:24:0x0056, B:28:0x006e, B:29:0x0074, B:30:0x0077, B:31:0x007d, B:32:0x0083, B:33:0x0089, B:34:0x008f, B:35:0x0095, B:36:0x009b, B:37:0x00a1, B:38:0x00a7, B:39:0x00ac, B:41:0x00b3, B:43:0x00ba, B:45:0x00c0, B:47:0x00c8), top: B:58:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:36:0x009b A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:11:0x002d, B:13:0x0033, B:22:0x004e, B:24:0x0056, B:28:0x006e, B:29:0x0074, B:30:0x0077, B:31:0x007d, B:32:0x0083, B:33:0x0089, B:34:0x008f, B:35:0x0095, B:36:0x009b, B:37:0x00a1, B:38:0x00a7, B:39:0x00ac, B:41:0x00b3, B:43:0x00ba, B:45:0x00c0, B:47:0x00c8), top: B:58:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00a1 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:11:0x002d, B:13:0x0033, B:22:0x004e, B:24:0x0056, B:28:0x006e, B:29:0x0074, B:30:0x0077, B:31:0x007d, B:32:0x0083, B:33:0x0089, B:34:0x008f, B:35:0x0095, B:36:0x009b, B:37:0x00a1, B:38:0x00a7, B:39:0x00ac, B:41:0x00b3, B:43:0x00ba, B:45:0x00c0, B:47:0x00c8), top: B:58:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a7 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:11:0x002d, B:13:0x0033, B:22:0x004e, B:24:0x0056, B:28:0x006e, B:29:0x0074, B:30:0x0077, B:31:0x007d, B:32:0x0083, B:33:0x0089, B:34:0x008f, B:35:0x0095, B:36:0x009b, B:37:0x00a1, B:38:0x00a7, B:39:0x00ac, B:41:0x00b3, B:43:0x00ba, B:45:0x00c0, B:47:0x00c8), top: B:58:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00cf  */
    /* JADX INFO: renamed from: c */
    final Integer m87933c() {
        Integer numValueOf;
        int i3;
        if (this.f93604f == null) {
            this.f93602d.m87960l();
            return null;
        }
        Long lM87934d = m87934d();
        if (lM87934d != null) {
            Cursor cursorQuery = this.f93604f.query(new DownloadManager.Query().setFilterById(lM87934d.longValue()));
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        numValueOf = Integer.valueOf(cursorQuery.getInt(cursorQuery.getColumnIndex("status")));
                    } else {
                        numValueOf = null;
                    }
                    if (numValueOf == null) {
                        if (numValueOf.intValue() == 16) {
                            Cursor cursor = (Cursor) Preconditions.checkNotNull(cursorQuery);
                            i3 = cursor.getInt(cursor.getColumnIndex("reason"));
                            if (i3 < 100 || i3 > 599) {
                                switch (i3) {
                                    case 1001:
                                        this.f93602d.m87956h();
                                        break;
                                    case 1002:
                                        this.f93602d.m87962n();
                                        break;
                                    case 1003:
                                    default:
                                        this.f93602d.m87963o();
                                        break;
                                    case 1004:
                                        this.f93602d.m87957i();
                                        break;
                                    case 1005:
                                        this.f93602d.m87961m();
                                        break;
                                    case 1006:
                                        this.f93602d.m87959k();
                                        break;
                                    case 1007:
                                        this.f93602d.m87954f();
                                        break;
                                    case 1008:
                                        this.f93602d.m87953e();
                                        break;
                                    case 1009:
                                        this.f93602d.m87955g();
                                        break;
                                }
                            } else {
                                this.f93602d.m87958j(i3);
                            }
                        }
                        Integer num = (numValueOf.intValue() != 2 || numValueOf.intValue() == 4 || numValueOf.intValue() == 1 || numValueOf.intValue() == 8 || numValueOf.intValue() == 16) ? numValueOf : null;
                        cursorQuery.close();
                        return num;
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                } catch (Throwable th) {
                    try {
                        cursorQuery.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } else {
                numValueOf = null;
                if (numValueOf == null) {
                    if (numValueOf.intValue() == 16) {
                        Cursor cursor2 = (Cursor) Preconditions.checkNotNull(cursorQuery);
                        i3 = cursor2.getInt(cursor2.getColumnIndex("reason"));
                        if (i3 < 100) {
                            switch (i3) {
                                case 1001:
                                    this.f93602d.m87956h();
                                    break;
                                case 1002:
                                    this.f93602d.m87962n();
                                    break;
                                case 1003:
                                default:
                                    this.f93602d.m87963o();
                                    break;
                                case 1004:
                                    this.f93602d.m87957i();
                                    break;
                                case 1005:
                                    this.f93602d.m87961m();
                                    break;
                                case 1006:
                                    this.f93602d.m87959k();
                                    break;
                                case 1007:
                                    this.f93602d.m87954f();
                                    break;
                                case 1008:
                                    this.f93602d.m87953e();
                                    break;
                                case 1009:
                                    this.f93602d.m87955g();
                                    break;
                            }
                        } else {
                            switch (i3) {
                                case 1001:
                                    this.f93602d.m87956h();
                                    break;
                                case 1002:
                                    this.f93602d.m87962n();
                                    break;
                                case 1003:
                                default:
                                    this.f93602d.m87963o();
                                    break;
                                case 1004:
                                    this.f93602d.m87957i();
                                    break;
                                case 1005:
                                    this.f93602d.m87961m();
                                    break;
                                case 1006:
                                    this.f93602d.m87959k();
                                    break;
                                case 1007:
                                    this.f93602d.m87954f();
                                    break;
                                case 1008:
                                    this.f93602d.m87953e();
                                    break;
                                case 1009:
                                    this.f93602d.m87955g();
                                    break;
                            }
                        }
                    }
                    if (numValueOf.intValue() != 2) {
                    }
                    cursorQuery.close();
                    return num;
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    final Long m87934d() {
        return this.f93606h.m87780d(this.f93601c);
    }

    /* JADX INFO: renamed from: e */
    final String m87935e() {
        return this.f93606h.m87779c(this.f93601c);
    }

    /* JADX INFO: renamed from: f */
    final void m87936f() {
        m87938h();
        this.f93606h.m87778b(this.f93601c);
        String strM87908b = zzac.m87908b(this.f93601c.m87877f());
        File fileM87847a = this.f93600b.m87847a(false);
        String[] strArrM87910d = zzac.m87910d(strM87908b);
        zzae.m87915g(fileM87847a, strArrM87910d[0], strArrM87910d[1]);
        zzae.m87915g(fileM87847a, strArrM87910d[1], strArrM87910d[0]);
        zzq zzqVar = new zzq();
        zzt zztVarM87907a = zzac.m87907a(strM87908b);
        int size = zztVarM87907a.size();
        for (int i3 = 0; i3 < size; i3++) {
            String str = (String) zztVarM87907a.get(i3);
            File file = new File(fileM87847a, str);
            if (file.exists() && !file.delete()) {
                zzqVar.zzc(str);
            }
        }
        zzt zztVarZzd = zzqVar.zzd();
        if (!zztVarZzd.isEmpty()) {
            throw new MlKitException("Couldn't delete model files ".concat(String.valueOf(TextUtils.join(", ", zztVarZzd))), 13);
        }
        this.f93608j.trySetException(new MlKitException("Download canceled", 1));
    }

    /* JADX INFO: renamed from: g */
    final void m87937g() {
        List list;
        Integer numM87933c = m87933c();
        if (numM87933c != null) {
            try {
                if (numM87933c.intValue() == 16 && (list = this.f93609k) != null && list.size() > m87929k()) {
                    this.f93606h.m87777a(this.f93601c);
                    m87930l();
                    return;
                }
            } catch (MlKitException e3) {
                this.f93608j.setException(e3);
                return;
            }
        }
        m87932b();
    }

    /* JADX INFO: renamed from: h */
    final void m87938h() throws MlKitException {
        Preconditions.checkHandlerThread(MLTaskExecutor.m87742b().m87745a());
        if (this.f93604f == null) {
            this.f93602d.m87960l();
            return;
        }
        Long lM87934d = m87934d();
        if (lM87934d == null) {
            return;
        }
        f93598n.m74616d("TranslateDLManager", "Cancel or remove existing downloading task: ".concat(lM87934d.toString()));
        if (this.f93604f.remove(lM87934d.longValue()) > 0 || m87933c() == null) {
            this.f93605g.m87810c(TranslateRemoteModel.m87876g(zzac.m87908b(this.f93601c.m87877f())), this.f93601c.m87727d());
            this.f93606h.m87777a(this.f93601c);
            List list = this.f93609k;
            if (list == null || list.isEmpty()) {
                return;
            }
            this.f93607i.edit().remove("last_uri_for_".concat(String.valueOf(((ModelInfo) this.f93609k.get(0)).m87758a()))).commit();
        }
    }

    /* JADX INFO: renamed from: i */
    final boolean m87939i(RemoteModel remoteModel, String str) {
        return !str.equals(this.f93606h.m87782g(remoteModel));
    }

    /* JADX INFO: renamed from: j */
    final boolean m87940j() {
        String strM87908b = zzac.m87908b(this.f93601c.m87877f());
        File fileM87847a = this.f93600b.m87847a(false);
        zzt zztVarM87907a = zzac.m87907a(strM87908b);
        int size = zztVarM87907a.size();
        int i3 = 0;
        while (i3 < size) {
            boolean zExists = new File(fileM87847a, (String) zztVarM87907a.get(i3)).exists();
            i3++;
            if (!zExists) {
                return false;
            }
        }
        return true;
    }
}
