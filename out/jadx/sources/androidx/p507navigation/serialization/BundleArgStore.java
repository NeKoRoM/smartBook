package androidx.p507navigation.serialization;

import android.os.Bundle;
import androidx.p507navigation.NavType;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000bR$\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000f¨\u0006\u0011"}, m150671d2 = {"Landroidx/navigation/serialization/BundleArgStore;", "Landroidx/navigation/serialization/ArgStore;", "", C14170v8.h.f104159W, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Ljava/lang/Object;", "", "a", "(Ljava/lang/String;)Z", "Landroid/os/Bundle;", "Landroid/os/Bundle;", "bundle", "", "Landroidx/navigation/NavType;", "Ljava/util/Map;", "typeMap", "navigation-common_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class BundleArgStore extends ArgStore {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Bundle bundle;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Map typeMap;

    @Override // androidx.p507navigation.serialization.ArgStore
    /* JADX INFO: renamed from: a */
    public boolean mo39067a(String key) {
        Intrinsics.m151744j(key, "key");
        return this.bundle.containsKey(key);
    }

    @Override // androidx.p507navigation.serialization.ArgStore
    /* JADX INFO: renamed from: b */
    public Object mo39068b(String key) {
        Intrinsics.m151744j(key, "key");
        NavType navType = (NavType) this.typeMap.get(key);
        if (navType != null) {
            return navType.mo38855a(this.bundle, key);
        }
        return null;
    }
}
