package coil.p513util;

import coil.p512size.Size;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\f¨\u0006\r"}, m150671d2 = {"Lcoil/util/ImmutableHardwareBitmapService;", "Lcoil/util/HardwareBitmapService;", "", "allowHardware", "<init>", "(Z)V", "Lcoil/size/Size;", "size", "a", "(Lcoil/size/Size;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Z", "Z", "coil-base_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
final class ImmutableHardwareBitmapService implements HardwareBitmapService {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final boolean allowHardware;

    public ImmutableHardwareBitmapService(boolean z2) {
        this.allowHardware = z2;
    }

    @Override // coil.p513util.HardwareBitmapService
    /* JADX INFO: renamed from: a */
    public boolean mo43375a(Size size) {
        return this.allowHardware;
    }

    @Override // coil.p513util.HardwareBitmapService
    /* JADX INFO: renamed from: b, reason: from getter */
    public boolean getAllowHardware() {
        return this.allowHardware;
    }
}
