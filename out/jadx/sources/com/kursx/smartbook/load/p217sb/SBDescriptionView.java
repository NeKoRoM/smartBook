package com.kursx.smartbook.load.p217sb;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.graphics.drawable.DrawableKt;
import coil.Coil;
import coil.ImageLoader;
import coil.ImageLoaders;
import coil.request.ImageRequest;
import coil.target.Target;
import coil.transform.CircleCropTransformation;
import com.json.C14170v8;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.load.BookDescriptionView;
import com.kursx.smartbook.load.R;
import com.kursx.smartbook.server.Backends;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.files.Files;
import com.kursx.smartbook.shared.model.C15665SB;
import com.mbridge.msdk.MBridgeConstans;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\b\u0016\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m150671d2 = {"Lcom/kursx/smartbook/load/sb/SBDescriptionView;", "Lcom/kursx/smartbook/load/BookDescriptionView;", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Ljava/io/File;", C14170v8.h.f104164b, "Lcom/kursx/smartbook/shared/model/SB;", "book", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/common/files/FilesManager;", "filesManager", "", "language", "Lcom/kursx/smartbook/server/Backends;", "backends", "<init>", "(Landroid/view/View;Ljava/io/File;Lcom/kursx/smartbook/shared/model/SB;Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;Lcom/kursx/smartbook/common/files/FilesManager;Ljava/lang/String;Lcom/kursx/smartbook/server/Backends;)V", "", "g", "(Lcom/kursx/smartbook/shared/model/SB;Landroid/view/View;)V", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "getRemoteConfig", "()Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "h", "Lcom/kursx/smartbook/common/files/FilesManager;", "f", "()Lcom/kursx/smartbook/common/files/FilesManager;", "i", "Lcom/kursx/smartbook/server/Backends;", "load_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public class SBDescriptionView extends BookDescriptionView {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final FilesManager filesManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Backends backends;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SBDescriptionView(View view, File file, C15665SB book, FirebaseRemoteConfig remoteConfig, FilesManager filesManager, String language, Backends backends) {
        super(file, view, language);
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(file, "file");
        Intrinsics.m151744j(book, "book");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(filesManager, "filesManager");
        Intrinsics.m151744j(language, "language");
        Intrinsics.m151744j(backends, "backends");
        this.remoteConfig = remoteConfig;
        this.filesManager = filesManager;
        this.backends = backends;
        TextView textView = (TextView) view.findViewById(R.id.f111087m);
        String string = view.getContext().getString(com.kursx.smartbook.shared.R.string.f117907x2);
        Intrinsics.m151743i(string, "getString(...)");
        textView.setText(book.m108862c(string));
        TextView textView2 = (TextView) view.findViewById(R.id.f111090p);
        String string2 = view.getContext().getString(com.kursx.smartbook.shared.R.string.f117907x2);
        Intrinsics.m151743i(string2, "getString(...)");
        textView2.setText(book.m108867h(string2));
        mo104058g(book, view);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final FilesManager getFilesManager() {
        return this.filesManager;
    }

    /* JADX INFO: renamed from: g */
    public void mo104058g(C15665SB book, View view) {
        Intrinsics.m151744j(book, "book");
        Intrinsics.m151744j(view, "view");
        View viewFindViewById = view.findViewById(R.id.f111091q);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        final ImageView imageView = (ImageView) viewFindViewById;
        try {
            if (this.filesManager.m101116l(book.mo100357o())) {
                File fileM101115k = this.filesManager.m101115k(book.mo100357o());
                ImageLoader imageLoaderM42789a = Coil.m42789a(imageView.getContext());
                ImageRequest.Builder builderM43219k = new ImageRequest.Builder(imageView.getContext()).m43215b(fileM101115k).m43219k(imageView);
                builderM43219k.m43222n(new CircleCropTransformation());
                imageLoaderM42789a.mo42823a(builderM43219k.m43214a());
            } else if (book.getIsWrapped()) {
                Integer numValueOf = Integer.valueOf(com.kursx.smartbook.res.R.drawable.f114258r);
                ImageLoader imageLoaderM42789a2 = Coil.m42789a(imageView.getContext());
                ImageRequest.Builder builderM43219k2 = new ImageRequest.Builder(imageView.getContext()).m43215b(numValueOf).m43219k(imageView);
                builderM43219k2.m43222n(new CircleCropTransformation());
                imageLoaderM42789a2.mo42823a(builderM43219k2.m43214a());
            } else {
                final File fileM101115k2 = this.filesManager.m101115k(book.mo100357o());
                String str = this.backends.m106045n() + "/file/" + book.mo100357o();
                Context context = imageView.getContext();
                Intrinsics.m151743i(context, "getContext(...)");
                ImageRequest imageRequestM43214a = new ImageRequest.Builder(context).m43215b(str).m43220l(new Target() { // from class: com.kursx.smartbook.load.sb.SBDescriptionView$setThumbnail$$inlined$target$default$1
                    @Override // coil.target.Target
                    /* JADX INFO: renamed from: a */
                    public void mo43230a(Drawable result) {
                        Files.f118226a.m108815h(DrawableKt.m27212b(result, 0, 0, null, 7, null), fileM101115k2);
                        ImageView imageView2 = imageView;
                        ImageLoader imageLoaderM42789a3 = Coil.m42789a(imageView2.getContext());
                        ImageRequest.Builder builderM43219k3 = new ImageRequest.Builder(imageView2.getContext()).m43215b(result).m43219k(imageView2);
                        builderM43219k3.m43222n(new CircleCropTransformation());
                        imageLoaderM42789a3.mo42823a(builderM43219k3.m43214a());
                    }

                    @Override // coil.target.Target
                    /* JADX INFO: renamed from: c */
                    public void mo43231c(Drawable placeholder) {
                    }

                    @Override // coil.target.Target
                    /* JADX INFO: renamed from: d */
                    public void mo43232d(Drawable error) {
                    }
                }).m43214a();
                Context context2 = imageView.getContext();
                Intrinsics.m151743i(context2, "getContext(...)");
                ImageLoaders.m42835a(context2).mo42823a(imageRequestM43214a);
            }
        } catch (OutOfMemoryError e3) {
            e3.printStackTrace();
        }
    }
}
