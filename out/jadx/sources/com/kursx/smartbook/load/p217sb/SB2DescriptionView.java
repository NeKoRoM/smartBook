package com.kursx.smartbook.load.p217sb;

import android.view.View;
import android.widget.ImageView;
import coil.Coil;
import coil.ImageLoader;
import coil.request.ImageRequest;
import coil.transform.CircleCropTransformation;
import com.json.C14170v8;
import com.kursx.smartbook.common.FileExtension;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.load.R;
import com.kursx.smartbook.server.Backends;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.model.C15665SB;
import com.mbridge.msdk.MBridgeConstans;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m150671d2 = {"Lcom/kursx/smartbook/load/sb/SB2DescriptionView;", "Lcom/kursx/smartbook/load/sb/SBDescriptionView;", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Ljava/io/File;", C14170v8.h.f104164b, "Lcom/kursx/smartbook/shared/model/SB;", "book", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/common/files/FilesManager;", "filesManager", "", "language", "Lcom/kursx/smartbook/server/Backends;", "backends", "<init>", "(Landroid/view/View;Ljava/io/File;Lcom/kursx/smartbook/shared/model/SB;Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;Lcom/kursx/smartbook/common/files/FilesManager;Ljava/lang/String;Lcom/kursx/smartbook/server/Backends;)V", "", "g", "(Lcom/kursx/smartbook/shared/model/SB;Landroid/view/View;)V", "load_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SB2DescriptionView extends SBDescriptionView {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SB2DescriptionView(View view, File file, C15665SB book, FirebaseRemoteConfig remoteConfig, FilesManager filesManager, String language, Backends backends) {
        super(view, file, book, remoteConfig, filesManager, language, backends);
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(file, "file");
        Intrinsics.m151744j(book, "book");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(filesManager, "filesManager");
        Intrinsics.m151744j(language, "language");
        Intrinsics.m151744j(backends, "backends");
    }

    @Override // com.kursx.smartbook.load.p217sb.SBDescriptionView
    /* JADX INFO: renamed from: g */
    public void mo104058g(C15665SB book, View view) {
        Intrinsics.m151744j(book, "book");
        Intrinsics.m151744j(view, "view");
        View viewFindViewById = view.findViewById(R.id.f111091q);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById;
        File fileM101113h = getFilesManager().m101113h(StringsKt.m157963J(book.mo100357o(), FileExtension.JPG.getValue(), "", false, 4, null));
        ImageLoader imageLoaderM42789a = Coil.m42789a(imageView.getContext());
        ImageRequest.Builder builderM43219k = new ImageRequest.Builder(imageView.getContext()).m43215b(fileM101113h).m43219k(imageView);
        builderM43219k.m43222n(new CircleCropTransformation());
        imageLoaderM42789a.mo42823a(builderM43219k.m43214a());
    }
}
