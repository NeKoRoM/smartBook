package coil.request;

import android.graphics.drawable.Drawable;
import coil.target.Target;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0006¨\u0006\u000b"}, m150671d2 = {"coil/request/ImageRequest$Builder$target$4", "Lcoil/target/Target;", "Landroid/graphics/drawable/Drawable;", "placeholder", "", "c", "(Landroid/graphics/drawable/Drawable;)V", "error", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "result", "a", "coil-base_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 176)
@SourceDebugExtension
public final class ImageRequest$Builder$target$4 implements Target {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Function1 f50372b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Function1 f50373c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ Function1 f50374d;

    @Override // coil.target.Target
    /* JADX INFO: renamed from: a */
    public void mo43230a(Drawable result) {
        this.f50374d.invoke(result);
    }

    @Override // coil.target.Target
    /* JADX INFO: renamed from: c */
    public void mo43231c(Drawable placeholder) {
        this.f50372b.invoke(placeholder);
    }

    @Override // coil.target.Target
    /* JADX INFO: renamed from: d */
    public void mo43232d(Drawable error) {
        this.f50373c.invoke(error);
    }
}
