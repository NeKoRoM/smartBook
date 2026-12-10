package com.google.mlkit.common.sdkinternal.model;

import android.app.DownloadManager;
import android.content.IntentFilter;
import android.database.Cursor;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.LongSparseArray;
import androidx.core.content.ContextCompat;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.mlkit_common.zzmu;
import com.google.android.gms.internal.mlkit_common.zzna;
import com.google.android.gms.internal.mlkit_common.zzry;
import com.google.android.gms.internal.mlkit_common.zzsh;
import com.google.android.gms.internal.mlkit_common.zzsk;
import com.google.android.gms.internal.mlkit_common.zzss;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.model.DownloadConditions;
import com.google.mlkit.common.model.RemoteModel;
import com.google.mlkit.common.sdkinternal.CommonUtils;
import com.google.mlkit.common.sdkinternal.MLTaskExecutor;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.ModelInfo;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
@KeepForSdk
public class RemoteModelDownloadManager {

    /* JADX INFO: renamed from: m */
    private static final GmsLogger f93404m = new GmsLogger("ModelDownloadManager", "");

    /* JADX INFO: renamed from: n */
    private static final Map f93405n = new HashMap();

    /* JADX INFO: renamed from: a */
    private final LongSparseArray f93406a = new LongSparseArray();

    /* JADX INFO: renamed from: b */
    private final LongSparseArray f93407b = new LongSparseArray();

    /* JADX INFO: renamed from: c */
    private final MlKitContext f93408c;

    /* JADX INFO: renamed from: d */
    private final DownloadManager f93409d;

    /* JADX INFO: renamed from: e */
    private final RemoteModel f93410e;

    /* JADX INFO: renamed from: f */
    private final ModelType f93411f;

    /* JADX INFO: renamed from: g */
    private final zzsh f93412g;

    /* JADX INFO: renamed from: h */
    private final SharedPrefManager f93413h;

    /* JADX INFO: renamed from: i */
    private final ModelFileHelper f93414i;

    /* JADX INFO: renamed from: j */
    private final ModelInfoRetrieverInterop f93415j;

    /* JADX INFO: renamed from: k */
    private final RemoteModelFileManager f93416k;

    /* JADX INFO: renamed from: l */
    private DownloadConditions f93417l;

    RemoteModelDownloadManager(MlKitContext mlKitContext, RemoteModel remoteModel, ModelFileHelper modelFileHelper, RemoteModelFileManager remoteModelFileManager, ModelInfoRetrieverInterop modelInfoRetrieverInterop, zzsh zzshVar) {
        this.f93408c = mlKitContext;
        this.f93411f = remoteModel.m87727d();
        this.f93410e = remoteModel;
        DownloadManager downloadManager = (DownloadManager) mlKitContext.m87754b().getSystemService("download");
        this.f93409d = downloadManager;
        this.f93412g = zzshVar;
        if (downloadManager == null) {
            f93404m.m74616d("ModelDownloadManager", "Download manager service is not available in the service.");
        }
        this.f93414i = modelFileHelper;
        this.f93413h = SharedPrefManager.m87776f(mlKitContext);
        this.f93415j = modelInfoRetrieverInterop;
        this.f93416k = remoteModelFileManager;
    }

    /* JADX INFO: renamed from: g */
    public static synchronized RemoteModelDownloadManager m87822g(MlKitContext mlKitContext, RemoteModel remoteModel, ModelFileHelper modelFileHelper, RemoteModelFileManager remoteModelFileManager, ModelInfoRetrieverInterop modelInfoRetrieverInterop) {
        Map map;
        try {
            map = f93405n;
            if (!map.containsKey(remoteModel)) {
                map.put(remoteModel, new RemoteModelDownloadManager(mlKitContext, remoteModel, modelFileHelper, remoteModelFileManager, modelInfoRetrieverInterop, zzss.zzb("common")));
            }
        } catch (Throwable th) {
            throw th;
        }
        return (RemoteModelDownloadManager) map.get(remoteModel);
    }

    /* JADX INFO: renamed from: t */
    private final Task m87830t(long j3) {
        MlKitContext mlKitContext = this.f93408c;
        ContextCompat.registerReceiver(mlKitContext.m87754b(), m87833w(j3), new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"), null, MLTaskExecutor.m87742b().m87745a(), 2);
        return m87831u(j3).getTask();
    }

    /* JADX INFO: renamed from: u */
    private final synchronized TaskCompletionSource m87831u(long j3) {
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f93407b.get(j3);
        if (taskCompletionSource != null) {
            return taskCompletionSource;
        }
        TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
        this.f93407b.put(j3, taskCompletionSource2);
        return taskCompletionSource2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public final MlKitException m87832v(Long l2) {
        DownloadManager downloadManager = this.f93409d;
        Cursor cursorQuery = null;
        if (downloadManager != null && l2 != null) {
            cursorQuery = downloadManager.query(new DownloadManager.Query().setFilterById(l2.longValue()));
        }
        int i3 = 13;
        String str = "Model downloading failed";
        if (cursorQuery != null && cursorQuery.moveToFirst()) {
            int i4 = cursorQuery.getInt(cursorQuery.getColumnIndex("reason"));
            if (i4 == 1006) {
                str = "Model downloading failed due to insufficient space on the device.";
                i3 = 101;
            } else {
                str = "Model downloading failed due to error code: " + i4 + " from Android DownloadManager";
            }
        }
        return new MlKitException(str, i3);
    }

    /* JADX INFO: renamed from: w */
    private final synchronized zzc m87833w(long j3) {
        zzc zzcVar = (zzc) this.f93406a.get(j3);
        if (zzcVar != null) {
            return zzcVar;
        }
        zzc zzcVar2 = new zzc(this, j3, m87831u(j3), null);
        this.f93406a.put(j3, zzcVar2);
        return zzcVar2;
    }

    /* JADX INFO: renamed from: x */
    private final synchronized Long m87834x(DownloadManager.Request request, ModelInfo modelInfo) {
        DownloadManager downloadManager = this.f93409d;
        if (downloadManager == null) {
            return null;
        }
        long jEnqueue = downloadManager.enqueue(request);
        f93404m.m74616d("ModelDownloadManager", "Schedule a new downloading task: " + jEnqueue);
        this.f93413h.m87787l(jEnqueue, modelInfo);
        this.f93412g.zzf(zzsk.zzg(), this.f93410e, zzmu.NO_ERROR, false, modelInfo.m87760c(), zzna.SCHEDULED);
        return Long.valueOf(jEnqueue);
    }

    /* JADX INFO: renamed from: y */
    private final synchronized Long m87835y(ModelInfo modelInfo, DownloadConditions downloadConditions) {
        try {
            Preconditions.checkNotNull(downloadConditions, "DownloadConditions can not be null");
            String strM87779c = this.f93413h.m87779c(this.f93410e);
            Integer numM87840e = m87840e();
            if (strM87779c != null && strM87779c.equals(modelInfo.m87758a()) && numM87840e != null) {
                Integer numM87840e2 = m87840e();
                if (numM87840e2 == null || (numM87840e2.intValue() != 8 && numM87840e2.intValue() != 16)) {
                    zzsh zzshVar = this.f93412g;
                    RemoteModel remoteModel = this.f93410e;
                    zzshVar.zzf(zzsk.zzg(), remoteModel, zzmu.NO_ERROR, false, remoteModel.m87727d(), zzna.DOWNLOADING);
                }
                f93404m.m74616d("ModelDownloadManager", "New model is already in downloading, do nothing.");
                return null;
            }
            GmsLogger gmsLogger = f93404m;
            gmsLogger.m74616d("ModelDownloadManager", "Need to download a new model.");
            m87844j();
            DownloadManager.Request request = new DownloadManager.Request(modelInfo.m87761d());
            if (this.f93414i.m87815h(modelInfo.m87759b(), modelInfo.m87760c())) {
                gmsLogger.m74616d("ModelDownloadManager", "Model update is enabled and have a previous downloaded model, use download condition");
                this.f93412g.zzf(zzsk.zzg(), this.f93410e, zzmu.NO_ERROR, false, modelInfo.m87760c(), zzna.UPDATE_AVAILABLE);
            }
            if (Build.VERSION.SDK_INT >= 24) {
                request.setRequiresCharging(downloadConditions.m87721a());
            }
            if (downloadConditions.m87722b()) {
                request.setAllowedNetworkTypes(2);
            }
            return m87834x(request, modelInfo);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public Task m87836a() {
        MlKitException mlKitException;
        ModelInfo modelInfoM87845q;
        this.f93412g.zzf(zzsk.zzg(), this.f93410e, zzmu.NO_ERROR, false, ModelType.UNKNOWN, zzna.EXPLICITLY_REQUESTED);
        Long lM87835y = null;
        try {
            modelInfoM87845q = m87845q();
            mlKitException = null;
        } catch (MlKitException e3) {
            mlKitException = e3;
            modelInfoM87845q = null;
        }
        try {
            Integer numM87840e = m87840e();
            Long lM87838c = m87838c();
            if (!m87843i() && (numM87840e == null || numM87840e.intValue() != 8)) {
                if (numM87840e != null && numM87840e.intValue() == 16) {
                    MlKitException mlKitExceptionM87832v = m87832v(lM87838c);
                    m87844j();
                    return Tasks.forException(mlKitExceptionM87832v);
                }
                if (numM87840e == null || (!(numM87840e.intValue() == 4 || numM87840e.intValue() == 2 || numM87840e.intValue() == 1) || lM87838c == null || m87839d() == null)) {
                    if (modelInfoM87845q != null) {
                        lM87835y = m87835y(modelInfoM87845q, this.f93417l);
                    }
                    return lM87835y == null ? Tasks.forException(new MlKitException("Failed to schedule the download task", 13, mlKitException)) : m87830t(lM87835y.longValue());
                }
                zzsh zzshVar = this.f93412g;
                zzry zzryVarZzg = zzsk.zzg();
                RemoteModel remoteModel = this.f93410e;
                zzshVar.zzf(zzryVarZzg, remoteModel, zzmu.NO_ERROR, false, remoteModel.m87727d(), zzna.DOWNLOADING);
                return m87830t(lM87838c.longValue());
            }
            if (modelInfoM87845q != null) {
                Long lM87835y2 = m87835y(modelInfoM87845q, this.f93417l);
                if (lM87835y2 != null) {
                    return m87830t(lM87835y2.longValue());
                }
                f93404m.m74620i("ModelDownloadManager", "Didn't schedule download for the updated model");
            }
            return Tasks.forResult(null);
        } catch (MlKitException e4) {
            return Tasks.forException(new MlKitException("Failed to ensure the model is downloaded.", 13, e4));
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized ParcelFileDescriptor m87837b() {
        DownloadManager downloadManager = this.f93409d;
        Long lM87838c = m87838c();
        ParcelFileDescriptor parcelFileDescriptorOpenDownloadedFile = null;
        if (downloadManager == null || lM87838c == null) {
            return null;
        }
        try {
            parcelFileDescriptorOpenDownloadedFile = downloadManager.openDownloadedFile(lM87838c.longValue());
        } catch (FileNotFoundException unused) {
            f93404m.m74618e("ModelDownloadManager", "Downloaded file is not found");
        }
        return parcelFileDescriptorOpenDownloadedFile;
    }

    /* JADX INFO: renamed from: c */
    public synchronized Long m87838c() {
        return this.f93413h.m87780d(this.f93410e);
    }

    /* JADX INFO: renamed from: d */
    public synchronized String m87839d() {
        return this.f93413h.m87779c(this.f93410e);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0041 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0043 A[Catch: all -> 0x0047, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0002, B:8:0x000f, B:19:0x0043, B:36:0x006f, B:43:0x007c, B:42:0x0079, B:39:0x0074, B:10:0x0027, B:12:0x002d, B:23:0x0049, B:25:0x0050, B:27:0x0057, B:29:0x005d, B:31:0x0065), top: B:48:0x0002, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0049 A[Catch: all -> 0x003c, TRY_ENTER, TryCatch #2 {all -> 0x003c, blocks: (B:10:0x0027, B:12:0x002d, B:23:0x0049, B:25:0x0050, B:27:0x0057, B:29:0x005d, B:31:0x0065), top: B:51:0x0027, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x006e  */
    /* JADX INFO: renamed from: e */
    public synchronized Integer m87840e() {
        Integer numValueOf;
        DownloadManager downloadManager = this.f93409d;
        Long lM87838c = m87838c();
        if (downloadManager != null && lM87838c != null) {
            Cursor cursorQuery = downloadManager.query(new DownloadManager.Query().setFilterById(lM87838c.longValue()));
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        numValueOf = Integer.valueOf(cursorQuery.getInt(cursorQuery.getColumnIndex("status")));
                    }
                    if (numValueOf == null) {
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
            }
            numValueOf = null;
            if (numValueOf == null) {
                if (numValueOf.intValue() != 2) {
                }
                cursorQuery.close();
                return num;
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public int m87841f(Long l2) {
        int columnIndex;
        DownloadManager downloadManager = this.f93409d;
        Cursor cursorQuery = null;
        if (downloadManager != null && l2 != null) {
            cursorQuery = downloadManager.query(new DownloadManager.Query().setFilterById(l2.longValue()));
        }
        if (cursorQuery == null || !cursorQuery.moveToFirst() || (columnIndex = cursorQuery.getColumnIndex("reason")) == -1) {
            return 0;
        }
        return cursorQuery.getInt(columnIndex);
    }

    /* JADX INFO: renamed from: h */
    public boolean m87842h() {
        try {
            if (m87843i()) {
                return true;
            }
        } catch (MlKitException unused) {
            f93404m.m74616d("ModelDownloadManager", "Failed to check if the model exist locally.");
        }
        Long lM87838c = m87838c();
        String strM87839d = m87839d();
        if (lM87838c == null || strM87839d == null) {
            f93404m.m74616d("ModelDownloadManager", "No new model is downloading.");
            m87844j();
            return false;
        }
        Integer numM87840e = m87840e();
        f93404m.m74616d("ModelDownloadManager", "Download Status code: ".concat(String.valueOf(numM87840e)));
        if (numM87840e != null) {
            return Objects.equal(numM87840e, 8) && m87846s(strM87839d) != null;
        }
        m87844j();
        return false;
    }

    /* JADX INFO: renamed from: i */
    public boolean m87843i() {
        return this.f93414i.m87815h(this.f93410e.mo87728e(), this.f93411f);
    }

    /* JADX INFO: renamed from: j */
    public synchronized void m87844j() {
        try {
            DownloadManager downloadManager = this.f93409d;
            Long lM87838c = m87838c();
            if (downloadManager != null && lM87838c != null) {
                f93404m.m74616d("ModelDownloadManager", "Cancel or remove existing downloading task: ".concat(lM87838c.toString()));
                if (this.f93409d.remove(lM87838c.longValue()) <= 0) {
                    if (m87840e() == null) {
                    }
                }
                ModelFileHelper modelFileHelper = this.f93414i;
                RemoteModel remoteModel = this.f93410e;
                modelFileHelper.m87810c(remoteModel.mo87728e(), remoteModel.m87727d());
                this.f93413h.m87777a(this.f93410e);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: q */
    final synchronized ModelInfo m87845q() {
        try {
            boolean zM87843i = m87843i();
            if (zM87843i) {
                zzsh zzshVar = this.f93412g;
                RemoteModel remoteModel = this.f93410e;
                zzshVar.zzf(zzsk.zzg(), remoteModel, zzmu.NO_ERROR, false, remoteModel.m87727d(), zzna.LIVE);
            }
            ModelInfoRetrieverInterop modelInfoRetrieverInterop = this.f93415j;
            if (modelInfoRetrieverInterop == null) {
                throw new MlKitException("Please include com.google.mlkit:linkfirebase sdk as your dependency when you try to download from Firebase.", 14);
            }
            ModelInfo modelInfoM87818a = modelInfoRetrieverInterop.m87818a(this.f93410e);
            if (modelInfoM87818a == null) {
                return null;
            }
            MlKitContext mlKitContext = this.f93408c;
            RemoteModel remoteModel2 = this.f93410e;
            String strM87758a = modelInfoM87818a.m87758a();
            SharedPrefManager sharedPrefManagerM87776f = SharedPrefManager.m87776f(mlKitContext);
            boolean zEquals = strM87758a.equals(sharedPrefManagerM87776f.m87781e(remoteModel2));
            boolean z2 = false;
            boolean z3 = true;
            if (zEquals && CommonUtils.m87739a(mlKitContext.m87754b()).equals(sharedPrefManagerM87776f.m87786k())) {
                f93404m.m74618e("ModelDownloadManager", "The model is incompatible with TFLite and the app is not upgraded, do not download");
                z3 = false;
            }
            if (!zM87843i) {
                this.f93413h.m87778b(this.f93410e);
            }
            boolean zEquals2 = modelInfoM87818a.m87758a().equals(SharedPrefManager.m87776f(this.f93408c).m87782g(this.f93410e));
            boolean z4 = !zEquals2;
            if (!z3) {
                z2 = z4;
            } else if (!zM87843i || !zEquals2) {
                return modelInfoM87818a;
            }
            if (zM87843i && (z2 ^ z3)) {
                return null;
            }
            throw new MlKitException("The model " + this.f93410e.m87725b() + " is incompatible with TFLite runtime", 100);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: s */
    public final File m87846s(String str) {
        GmsLogger gmsLogger = f93404m;
        gmsLogger.m74616d("ModelDownloadManager", "Model downloaded successfully");
        this.f93412g.zzf(zzsk.zzg(), this.f93410e, zzmu.NO_ERROR, true, this.f93411f, zzna.SUCCEEDED);
        ParcelFileDescriptor parcelFileDescriptorM87837b = m87837b();
        if (parcelFileDescriptorM87837b == null) {
            m87844j();
            return null;
        }
        gmsLogger.m74616d("ModelDownloadManager", "moving downloaded model from external storage to private folder.");
        try {
            return this.f93416k.m87848b(parcelFileDescriptorM87837b, str, this.f93410e);
        } finally {
            m87844j();
        }
    }
}
