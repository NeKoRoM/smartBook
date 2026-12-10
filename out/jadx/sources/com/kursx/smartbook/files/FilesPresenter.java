package com.kursx.smartbook.files;

import android.content.Context;
import android.content.Intent;
import com.json.C14170v8;
import com.kursx.smartbook.common.FileExtension;
import com.kursx.smartbook.files.FilesMvpView;
import com.kursx.smartbook.prefs.KeyValue;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.FileSystemStateManager;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.Util;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.kursx.smartbook.shared.mvp.BasePresenter;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.services.UnityAdsConstants;
import dagger.hilt.android.scopes.ActivityScoped;
import java.io.File;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@ActivityScoped
@Metadata(m150670d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00028\u00000\u0004B\u0019\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ)\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010)\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R$\u0010/\u001a\u0012\u0012\u0004\u0012\u00020+0*j\b\u0012\u0004\u0012\u00020+`,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R$\u00101\u001a\u0012\u0012\u0004\u0012\u00020\u001d0*j\b\u0012\u0004\u0012\u00020\u001d`,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010.R\u001c\u00105\u001a\b\u0012\u0004\u0012\u00020\u001d028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104¨\u00066"}, m150671d2 = {"Lcom/kursx/smartbook/files/FilesPresenter;", "Lcom/kursx/smartbook/files/FilesMvpView;", "V", "Lcom/kursx/smartbook/shared/mvp/BasePresenter;", "Lcom/kursx/smartbook/files/FilesMvpPresenter;", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/shared/StringResource;", "stringResource", "<init>", "(Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/StringResource;)V", "Lcom/kursx/smartbook/files/FilesAdapter;", "adapter", "Lkotlin/Function2;", "", "Landroid/content/Context;", "", CampaignEx.JSON_KEY_AD_K, "(Lcom/kursx/smartbook/files/FilesAdapter;)Lkotlin/jvm/functions/Function2;", "Landroid/content/Intent;", "intent", "Ljava/io/File;", TtmlNode.TAG_P, "(Landroid/content/Intent;)Ljava/io/File;", C14170v8.h.f104164b, "x", "(Ljava/io/File;)V", "w", "()V", "", "name", "A", "(Ljava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/prefs/Preferences;", "getPrefs", "()Lcom/kursx/smartbook/prefs/Preferences;", "c", "Lcom/kursx/smartbook/shared/StringResource;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/io/File;", "currentDir", "Ljava/util/ArrayList;", "Lcom/kursx/smartbook/files/FileItem;", "Lkotlin/collections/ArrayList;", "e", "Ljava/util/ArrayList;", "directoryList", "f", "storages", "", "g", "Ljava/util/List;", "extensions", "files_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FilesPresenter<V extends FilesMvpView> extends BasePresenter<V> implements FilesMvpPresenter<V> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final StringResource stringResource;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private File currentDir;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final ArrayList directoryList;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final ArrayList storages;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private List extensions;

    public FilesPresenter(Preferences prefs, StringResource stringResource) {
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(stringResource, "stringResource");
        this.prefs = prefs;
        this.stringResource = stringResource;
        this.currentDir = new File(prefs.m104946g(FileSystemStateManager.INSTANCE.m108288a()));
        this.directoryList = new ArrayList();
        this.storages = new ArrayList();
        List listY1 = ArraysKt.m151013y1(FileExtension.INSTANCE.m101045a());
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listY1, 10));
        Iterator it = listY1.iterator();
        while (it.hasNext()) {
            arrayList.add(((FileExtension) it.next()).getValue());
        }
        this.extensions = arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public static final Unit m102965z(FilesAdapter filesAdapter, FilesPresenter filesPresenter, int i3, Context context) {
        Intrinsics.m151744j(context, "context");
        FileItem fileItemM102952i = filesAdapter.m102952i(i3);
        Intrinsics.m151741g(fileItemM102952i);
        if (fileItemM102952i.getType() != FileItem.Type.DIR && fileItemM102952i.getType() != FileItem.Type.UP) {
            Preferences preferences = filesPresenter.prefs;
            KeyValue keyValueM108288a = FileSystemStateManager.INSTANCE.m108288a();
            String string = filesPresenter.currentDir.toString();
            Intrinsics.m151743i(string, "toString(...)");
            preferences.m104962y(keyValueM108288a, string);
            filesPresenter.m102966A(fileItemM102952i.getName());
        } else if (Intrinsics.m151739e(fileItemM102952i.getName(), UnityAdsConstants.DefaultUrls.AD_ASSET_PATH)) {
            FilesMvpView filesMvpView = (FilesMvpView) filesPresenter.mo108887s();
            String string2 = context.getString(com.kursx.smartbook.shared.R.string.f117473B4);
            Intrinsics.m151743i(string2, "getString(...)");
            filesMvpView.mo102938M(string2);
            filesPresenter.directoryList.clear();
            Iterator it = Util.f118038a.m108591f().iterator();
            while (it.hasNext()) {
                filesPresenter.directoryList.add(new FileItem("Internal memory", "", (String) it.next(), FileItem.Type.DIR, null));
            }
            Iterator it2 = Util.f118038a.m108590e().iterator();
            while (it2.hasNext()) {
                filesPresenter.directoryList.add(new FileItem("SD card", "", (String) it2.next(), FileItem.Type.DIR, null));
            }
            ((FilesMvpView) filesPresenter.mo108887s()).mo102939c(filesPresenter.directoryList);
        } else {
            filesPresenter.currentDir = new File(fileItemM102952i.getPath());
            FilesMvpView filesMvpView2 = (FilesMvpView) filesPresenter.mo108887s();
            String name = filesPresenter.currentDir.getName();
            Intrinsics.m151743i(name, "getName(...)");
            filesMvpView2.mo102938M(name);
            filesPresenter.mo102962w();
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: A */
    public void m102966A(String name) {
        Intrinsics.m151744j(name, "name");
        File file = new File(this.currentDir, name);
        String strM108765d = StringExtensionsKt.m108765d(name);
        FilesMvpView filesMvpView = (FilesMvpView) mo108887s();
        FileExtension[] fileExtensionArrM101045a = FileExtension.INSTANCE.m101045a();
        ArrayList arrayList = new ArrayList(fileExtensionArrM101045a.length);
        for (FileExtension fileExtension : fileExtensionArrM101045a) {
            arrayList.add(fileExtension.getValue());
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        if (StringExtensionsKt.m108764c(strM108765d, (String[]) Arrays.copyOf(strArr, strArr.length))) {
            filesMvpView.mo102937G(file);
        }
    }

    @Override // com.kursx.smartbook.files.FilesMvpPresenter
    /* JADX INFO: renamed from: k */
    public Function2 mo102960k(final FilesAdapter adapter) {
        Intrinsics.m151744j(adapter, "adapter");
        return new Function2() { // from class: com.kursx.smartbook.files.h
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return FilesPresenter.m102965z(adapter, this, ((Integer) obj).intValue(), (Context) obj2);
            }
        };
    }

    @Override // com.kursx.smartbook.files.FilesMvpPresenter
    /* JADX INFO: renamed from: p */
    public File mo102961p(Intent intent) {
        Intrinsics.m151744j(intent, "intent");
        ArrayList arrayList = this.storages;
        Util util = Util.f118038a;
        arrayList.addAll(util.m108590e());
        this.storages.addAll(util.m108591f());
        String stringExtra = intent.getStringExtra("CURRENT_PATH");
        if (stringExtra != null) {
            this.currentDir = new File(stringExtra);
        }
        if (!this.currentDir.exists()) {
            FileSystemStateManager.Companion companion = FileSystemStateManager.INSTANCE;
            this.currentDir = new File((String) companion.m108288a().getDefaultValue());
            Preferences preferences = this.prefs;
            KeyValue keyValueM108288a = companion.m108288a();
            String absolutePath = this.currentDir.getAbsolutePath();
            Intrinsics.m151743i(absolutePath, "getAbsolutePath(...)");
            preferences.m104962y(keyValueM108288a, absolutePath);
        }
        mo102962w();
        return this.currentDir;
    }

    @Override // com.kursx.smartbook.files.FilesMvpPresenter
    /* JADX INFO: renamed from: w */
    public void mo102962w() {
        File[] fileArrListFiles = this.currentDir.listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        this.directoryList.clear();
        ArrayList arrayList = new ArrayList();
        for (File file : fileArrListFiles) {
            String str = DateFormat.getDateTimeInstance().format((Date) new java.sql.Date(file.lastModified()));
            if (!file.isDirectory()) {
                String name = file.getName();
                for (String str2 : this.extensions) {
                    Intrinsics.m151741g(name);
                    if (StringExtensionsKt.m108764c(name, str2)) {
                        String name2 = file.getName();
                        Intrinsics.m151743i(name2, "getName(...)");
                        Intrinsics.m151741g(str);
                        String absolutePath = file.getAbsolutePath();
                        Intrinsics.m151743i(absolutePath, "getAbsolutePath(...)");
                        arrayList.add(new FileItem(name2, str, absolutePath, FileItem.Type.FILE, file));
                        break;
                    }
                }
            } else {
                ArrayList arrayList2 = this.directoryList;
                String name3 = file.getName();
                Intrinsics.m151743i(name3, "getName(...)");
                Intrinsics.m151741g(str);
                String absolutePath2 = file.getAbsolutePath();
                Intrinsics.m151743i(absolutePath2, "getAbsolutePath(...)");
                arrayList2.add(new FileItem(name3, str, absolutePath2, FileItem.Type.DIR, file));
            }
        }
        CollectionsKt.m151058C(this.directoryList);
        CollectionsKt.m151058C(arrayList);
        this.directoryList.addAll(arrayList);
        String absolutePath3 = this.currentDir.getAbsolutePath();
        Intrinsics.m151743i(absolutePath3, "getAbsolutePath(...)");
        String name4 = this.currentDir.getName();
        Intrinsics.m151743i(name4, "getName(...)");
        String strJ = StringsKt.m157963J(absolutePath3, name4, "", false, 4, null);
        if ((Intrinsics.m151739e(this.currentDir.getPath(), UnityAdsConstants.DefaultUrls.AD_ASSET_PATH) && Intrinsics.m151739e(strJ, UnityAdsConstants.DefaultUrls.AD_ASSET_PATH)) || this.storages.contains(this.currentDir.getPath())) {
            this.directoryList.add(0, new FileItem(strJ, "", strJ, FileItem.Type.UP, null));
        } else {
            ArrayList arrayList3 = this.directoryList;
            String strInvoke = this.stringResource.invoke(com.kursx.smartbook.shared.R.string.f117784j5, new Object[0]);
            String parent = this.currentDir.getParent();
            arrayList3.add(0, new FileItem(strInvoke, "", parent == null ? UnityAdsConstants.DefaultUrls.AD_ASSET_PATH : parent, FileItem.Type.UP, null));
        }
        ((FilesMvpView) mo108887s()).mo102939c(this.directoryList);
    }

    @Override // com.kursx.smartbook.files.FilesMvpPresenter
    /* JADX INFO: renamed from: x */
    public void mo102963x(File file) {
        Intrinsics.m151744j(file, "file");
        this.currentDir = file;
    }
}
