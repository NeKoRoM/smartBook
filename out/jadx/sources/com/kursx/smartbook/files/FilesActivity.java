package com.kursx.smartbook.files;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.result.ActivityResultCallback;
import androidx.view.result.ActivityResultLauncher;
import androidx.view.result.contract.ActivityResultContracts;
import com.afollestad.materialdialogs.MaterialDialog;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.shared.DestinationActivity;
import com.kursx.smartbook.shared.DialogBuilder;
import com.kursx.smartbook.shared.Util;
import com.kursx.smartbook.shared.files.Files;
import com.kursx.smartbook.shared.routing.Router;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.hilt.android.AndroidEntryPoint;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0016\u001a\u00020\u00072\u0016\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u00130\u0012j\b\u0012\u0004\u0012\u00020\u0013`\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0004J\u0017\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b \u0010\u001cJ\u000f\u0010!\u001a\u00020\u0007H\u0016¢\u0006\u0004\b!\u0010\u0004R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R\"\u0010-\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R(\u00105\u001a\b\u0012\u0004\u0012\u00020\u00020.8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u0010=\u001a\u0002068\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010E\u001a\u00020>8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010J\u001a\u0010\u0012\f\u0012\n G*\u0004\u0018\u00010\n0\n0F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010I¨\u0006K"}, m150671d2 = {"Lcom/kursx/smartbook/files/FilesActivity;", "Lcom/kursx/smartbook/shared/BaseActivity;", "Lcom/kursx/smartbook/files/FilesMvpView;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "path", "M", "(Ljava/lang/String;)V", "Ljava/io/File;", C14170v8.h.f104164b, RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Ljava/io/File;)V", "Ljava/util/ArrayList;", "Lcom/kursx/smartbook/files/FileItem;", "Lkotlin/collections/ArrayList;", "list", "c", "(Ljava/util/ArrayList;)V", C14170v8.h.f104203u0, "", C14170v8.h.f104147L, CampaignEx.JSON_KEY_AD_Q, "(I)V", "", "e", "()Z", TtmlNode.TAG_P, "j0", "Landroid/widget/TextView;", "j", "Landroid/widget/TextView;", "pathTextView", "Lcom/kursx/smartbook/files/FilesAdapter;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/files/FilesAdapter;", "w0", "()Lcom/kursx/smartbook/files/FilesAdapter;", "setAdapter", "(Lcom/kursx/smartbook/files/FilesAdapter;)V", "adapter", "Lcom/kursx/smartbook/files/FilesMvpPresenter;", "l", "Lcom/kursx/smartbook/files/FilesMvpPresenter;", "x0", "()Lcom/kursx/smartbook/files/FilesMvpPresenter;", "setPresenter", "(Lcom/kursx/smartbook/files/FilesMvpPresenter;)V", "presenter", "Lcom/kursx/smartbook/common/files/FilesManager;", "m", "Lcom/kursx/smartbook/common/files/FilesManager;", "getFilesManager", "()Lcom/kursx/smartbook/common/files/FilesManager;", "setFilesManager", "(Lcom/kursx/smartbook/common/files/FilesManager;)V", "filesManager", "Lcom/kursx/smartbook/shared/routing/Router;", C13832nb.f102296q, "Lcom/kursx/smartbook/shared/routing/Router;", "y0", "()Lcom/kursx/smartbook/shared/routing/Router;", "setRouter", "(Lcom/kursx/smartbook/shared/routing/Router;)V", "router", "Landroidx/activity/result/ActivityResultLauncher;", "kotlin.jvm.PlatformType", "o", "Landroidx/activity/result/ActivityResultLauncher;", "permissionLauncher", "files_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
public final class FilesActivity extends Hilt_FilesActivity implements FilesMvpView {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private TextView pathTextView;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public FilesAdapter adapter;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public FilesMvpPresenter presenter;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public FilesManager filesManager;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public Router router;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final ActivityResultLauncher permissionLauncher;

    public FilesActivity() {
        ActivityResultLauncher activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.RequestPermission(), new ActivityResultCallback() { // from class: com.kursx.smartbook.files.e
            @Override // androidx.view.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                FilesActivity.m102936z0(this.f109634b, (Boolean) obj);
            }
        });
        Intrinsics.m151743i(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.permissionLauncher = activityResultLauncherRegisterForActivityResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v0 */
    public static final Unit m102935v0(File file, FilesActivity filesActivity, int i3, MaterialDialog it) {
        Intrinsics.m151744j(it, "it");
        if (file.isDirectory()) {
            try {
                Files.f118226a.m108812e(file);
                filesActivity.m102943w0().getItems().remove(i3);
                filesActivity.m102943w0().notifyItemRemoved(i3);
            } catch (IOException e3) {
                String localizedMessage = e3.getLocalizedMessage();
                if (localizedMessage == null) {
                    localizedMessage = filesActivity.getString(com.kursx.smartbook.shared.R.string.f117566L7);
                    Intrinsics.m151743i(localizedMessage, "getString(...)");
                }
                filesActivity.mo102099r(localizedMessage);
            }
        } else if (file.delete()) {
            filesActivity.m102943w0().getItems().remove(i3);
            filesActivity.m102943w0().notifyItemRemoved(i3);
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z0 */
    public static final void m102936z0(FilesActivity filesActivity, Boolean bool) {
        if (bool.booleanValue()) {
            filesActivity.m102944x0().mo102962w();
        }
    }

    @Override // com.kursx.smartbook.files.FilesMvpView
    /* JADX INFO: renamed from: G */
    public void mo102937G(File file) {
        Intrinsics.m151744j(file, "file");
        Router.DefaultImpls.m108934c(m102945y0(), DestinationActivity.Load.f117281b, null, true, false, Uri.fromFile(file), 10, null);
    }

    @Override // com.kursx.smartbook.files.FilesMvpView
    /* JADX INFO: renamed from: M */
    public void mo102938M(String path) {
        Intrinsics.m151744j(path, "path");
        TextView textView = this.pathTextView;
        if (textView == null) {
            Intrinsics.m151734B("pathTextView");
            textView = null;
        }
        textView.setText(path);
    }

    @Override // com.kursx.smartbook.files.FilesMvpView
    /* JADX INFO: renamed from: c */
    public void mo102939c(ArrayList list) {
        Intrinsics.m151744j(list, "list");
        m102943w0().getItems().clear();
        m102943w0().getItems().addAll(list);
        m102943w0().notifyDataSetChanged();
    }

    @Override // com.kursx.smartbook.files.FilesMvpView
    /* JADX INFO: renamed from: e */
    public boolean mo102940e() {
        return Build.VERSION.SDK_INT < 23 || checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0;
    }

    @Override // com.kursx.smartbook.shared.BaseActivity
    /* JADX INFO: renamed from: j0 */
    public void mo100492j0() {
        FileItem fileItemM102952i = m102943w0().m102952i(0);
        if (fileItemM102952i == null || fileItemM102952i.getType() != FileItem.Type.UP) {
            super.mo100492j0();
            return;
        }
        File file = new File(fileItemM102952i.getPath());
        m102944x0().mo102963x(new File(fileItemM102952i.getPath()));
        String name = file.getName();
        Intrinsics.m151743i(name, "getName(...)");
        mo102938M(name);
        m102944x0().mo102962w();
    }

    @Override // com.kursx.smartbook.files.Hilt_FilesActivity, com.kursx.smartbook.shared.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.f109624a);
        this.pathTextView = (TextView) findViewById(R.id.f109623i);
        View viewFindViewById = findViewById(R.id.f109621g);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        m102944x0().mo108886l(this);
        FilesMvpPresenter filesMvpPresenterM102944x0 = m102944x0();
        Intent intent = getIntent();
        Intrinsics.m151743i(intent, "getIntent(...)");
        File fileMo102961p = filesMvpPresenterM102944x0.mo102961p(intent);
        TextView textView = this.pathTextView;
        if (textView == null) {
            Intrinsics.m151734B("pathTextView");
            textView = null;
        }
        textView.setText(fileMo102961p.getName());
        recyclerView.setAdapter(m102943w0());
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        m102943w0().m102957o(m102944x0().mo102960k(m102943w0()));
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (Util.f118038a.m108587b(this, this.permissionLauncher)) {
            m102944x0().mo102962w();
        }
    }

    @Override // com.kursx.smartbook.files.FilesMvpView
    /* JADX INFO: renamed from: p */
    public void mo102941p(final int position) {
        if (((FileItem) m102943w0().getItems().get(position)).getCom.ironsource.v8.h.b java.lang.String() != null) {
            final File file = ((FileItem) m102943w0().getItems().get(position)).getCom.ironsource.v8.h.b java.lang.String();
            Intrinsics.m151741g(file);
            MaterialDialog.m43401q(MaterialDialog.m43403v(MaterialDialog.m43405y(DialogBuilder.f117290a.m108233d(this), null, getString(com.kursx.smartbook.shared.R.string.f117887v0) + " " + file.getName() + "?", 1, null), Integer.valueOf(android.R.string.ok), null, new Function1() { // from class: com.kursx.smartbook.files.f
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return FilesActivity.m102935v0(file, this, position, (MaterialDialog) obj);
                }
            }, 2, null), Integer.valueOf(com.kursx.smartbook.shared.R.string.f117621S), null, null, 6, null).show();
        }
    }

    @Override // com.kursx.smartbook.files.FilesMvpView
    /* JADX INFO: renamed from: q */
    public void mo102942q(int position) {
        m102943w0().getListener().invoke(Integer.valueOf(position), this);
    }

    /* JADX INFO: renamed from: w0 */
    public final FilesAdapter m102943w0() {
        FilesAdapter filesAdapter = this.adapter;
        if (filesAdapter != null) {
            return filesAdapter;
        }
        Intrinsics.m151734B("adapter");
        return null;
    }

    /* JADX INFO: renamed from: x0 */
    public final FilesMvpPresenter m102944x0() {
        FilesMvpPresenter filesMvpPresenter = this.presenter;
        if (filesMvpPresenter != null) {
            return filesMvpPresenter;
        }
        Intrinsics.m151734B("presenter");
        return null;
    }

    /* JADX INFO: renamed from: y0 */
    public final Router m102945y0() {
        Router router = this.router;
        if (router != null) {
            return router;
        }
        Intrinsics.m151734B("router");
        return null;
    }
}
