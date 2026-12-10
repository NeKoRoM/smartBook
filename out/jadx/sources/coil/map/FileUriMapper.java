package coil.map;

import android.net.Uri;
import coil.p513util.Utils;
import coil.request.Options;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\b\u0010\tJ!\u0010\f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m150671d2 = {"Lcoil/map/FileUriMapper;", "Lcoil/map/Mapper;", "Landroid/net/Uri;", "Ljava/io/File;", "<init>", "()V", "data", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/net/Uri;)Z", "Lcoil/request/Options;", "options", "c", "(Landroid/net/Uri;Lcoil/request/Options;)Ljava/io/File;", "coil-base_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FileUriMapper implements Mapper<Uri, File> {
    /* JADX INFO: renamed from: b */
    private final boolean m43051b(Uri data) {
        if (Utils.m43358r(data)) {
            return false;
        }
        String scheme = data.getScheme();
        if (scheme != null && !Intrinsics.m151739e(scheme, C14170v8.h.f104164b)) {
            return false;
        }
        String path = data.getPath();
        if (path == null) {
            path = "";
        }
        return StringsKt.m158002T0(path, '/', false, 2, null) && Utils.m43349i(data) != null;
    }

    @Override // coil.map.Mapper
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public File mo43049a(Uri data, Options options) {
        if (!m43051b(data)) {
            return null;
        }
        if (!Intrinsics.m151739e(data.getScheme(), C14170v8.h.f104164b)) {
            return new File(data.toString());
        }
        String path = data.getPath();
        if (path != null) {
            return new File(path);
        }
        return null;
    }
}
