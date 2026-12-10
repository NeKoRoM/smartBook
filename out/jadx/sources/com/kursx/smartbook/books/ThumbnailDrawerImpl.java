package com.kursx.smartbook.books;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.core.graphics.drawable.DrawableKt;
import coil.Coil;
import coil.ImageLoader;
import coil.ImageLoaders;
import coil.p512size.Size;
import coil.request.ImageRequest;
import coil.target.Target;
import coil.transform.Transformation;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.p211db.ThumbnailDrawer;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.server.Backends;
import com.kursx.smartbook.shared.files.Files;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.File;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000G\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\b\u0004*\u0001\u001d\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001e¨\u0006 "}, m150671d2 = {"Lcom/kursx/smartbook/books/ThumbnailDrawerImpl;", "Lcom/kursx/smartbook/db/ThumbnailDrawer;", "Lcom/kursx/smartbook/common/files/FilesManager;", "filesManager", "Lcom/kursx/smartbook/server/Backends;", "backends", "<init>", "(Lcom/kursx/smartbook/common/files/FilesManager;Lcom/kursx/smartbook/server/Backends;)V", "", "url", "Landroid/widget/ImageView;", "imageView", "Ljava/io/File;", "thumbnailFile", "", "c", "(Ljava/lang/String;Landroid/widget/ImageView;Ljava/io/File;)V", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "a", "(Lcom/kursx/smartbook/db/table/BookEntity;Landroid/widget/ImageView;)V", "thumbnail", "hash", "", "isXML", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Ljava/lang/String;ZLandroid/widget/ImageView;)V", "Lcom/kursx/smartbook/common/files/FilesManager;", "Lcom/kursx/smartbook/server/Backends;", "com/kursx/smartbook/books/ThumbnailDrawerImpl$transformation$1", "Lcom/kursx/smartbook/books/ThumbnailDrawerImpl$transformation$1;", "transformation", "books_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ThumbnailDrawerImpl implements ThumbnailDrawer {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final FilesManager filesManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Backends backends;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ThumbnailDrawerImpl$transformation$1 transformation;

    /* JADX WARN: Type inference failed for: r2v1, types: [com.kursx.smartbook.books.ThumbnailDrawerImpl$transformation$1] */
    public ThumbnailDrawerImpl(FilesManager filesManager, Backends backends) {
        Intrinsics.m151744j(filesManager, "filesManager");
        Intrinsics.m151744j(backends, "backends");
        this.filesManager = filesManager;
        this.backends = backends;
        this.transformation = new Transformation() { // from class: com.kursx.smartbook.books.ThumbnailDrawerImpl$transformation$1

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final String cacheKey = "CustomTransformation";

            @Override // coil.transform.Transformation
            /* JADX INFO: renamed from: a, reason: from getter */
            public String getCacheKey() {
                return this.cacheKey;
            }

            @Override // coil.transform.Transformation
            /* JADX INFO: renamed from: b */
            public Object mo43309b(Bitmap bitmap, Size size, Continuation continuation) {
                if (bitmap.getWidth() < bitmap.getHeight()) {
                    return bitmap;
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, (bitmap.getWidth() / 2) - (bitmap.getHeight() / 2), 0, bitmap.getHeight(), bitmap.getHeight());
                Intrinsics.m151741g(bitmapCreateBitmap);
                return bitmapCreateBitmap;
            }
        };
    }

    /* JADX INFO: renamed from: c */
    private final void m100566c(String url, final ImageView imageView, final File thumbnailFile) {
        Context context = imageView.getContext();
        Intrinsics.m151743i(context, "getContext(...)");
        ImageRequest imageRequestM43214a = new ImageRequest.Builder(context).m43215b(url).m43220l(new Target() { // from class: com.kursx.smartbook.books.ThumbnailDrawerImpl$load$$inlined$target$default$1
            @Override // coil.target.Target
            /* JADX INFO: renamed from: a */
            public void mo43230a(Drawable result) {
                Files.f118226a.m108815h(DrawableKt.m27212b(result, 0, 0, null, 7, null), thumbnailFile);
                ImageView imageView2 = imageView;
                Coil.m42789a(imageView2.getContext()).mo42823a(new ImageRequest.Builder(imageView2.getContext()).m43215b(result).m43219k(imageView2).m43214a());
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

    @Override // com.kursx.smartbook.p211db.ThumbnailDrawer
    /* JADX INFO: renamed from: a */
    public void mo100567a(BookEntity bookEntity, ImageView imageView) {
        Intrinsics.m151744j(bookEntity, "bookEntity");
        Intrinsics.m151744j(imageView, "imageView");
        mo100568b(bookEntity.m101719x(), bookEntity.getHash(), bookEntity.m101678K(), imageView);
    }

    @Override // com.kursx.smartbook.p211db.ThumbnailDrawer
    /* JADX INFO: renamed from: b */
    public void mo100568b(String thumbnail, String hash, boolean isXML, ImageView imageView) {
        Intrinsics.m151744j(thumbnail, "thumbnail");
        Intrinsics.m151744j(hash, "hash");
        Intrinsics.m151744j(imageView, "imageView");
        Coil.m42789a(imageView.getContext()).mo42823a(new ImageRequest.Builder(imageView.getContext()).m43215b(Integer.valueOf(com.kursx.smartbook.res.R.drawable.f114258r)).m43219k(imageView).m43214a());
        try {
            File fileM101115k = this.filesManager.m101115k(thumbnail);
            if (fileM101115k.exists()) {
                if (isXML) {
                    ImageLoader imageLoaderM42789a = Coil.m42789a(imageView.getContext());
                    ImageRequest.Builder builderM43219k = new ImageRequest.Builder(imageView.getContext()).m43215b(fileM101115k).m43219k(imageView);
                    builderM43219k.m43222n(this.transformation);
                    imageLoaderM42789a.mo42823a(builderM43219k.m43214a());
                } else {
                    Coil.m42789a(imageView.getContext()).mo42823a(new ImageRequest.Builder(imageView.getContext()).m43215b(fileM101115k).m43219k(imageView).m43214a());
                }
            } else if (new Regex("[a-z\\d]{15}").m157911i(thumbnail) || new Regex("[a-z\\d]{46}").m157911i(thumbnail)) {
                m100566c(this.backends.m106045n() + "/file/" + thumbnail, imageView, fileM101115k);
            }
        } catch (OutOfMemoryError e3) {
            e3.printStackTrace();
        }
    }
}
