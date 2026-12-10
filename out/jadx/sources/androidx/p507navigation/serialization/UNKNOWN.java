package androidx.p507navigation.serialization;

import android.os.Bundle;
import androidx.p507navigation.NavType;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\bÀ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\"\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m150671d2 = {"Landroidx/navigation/serialization/UNKNOWN;", "Landroidx/navigation/NavType;", "", "<init>", "()V", "Landroid/os/Bundle;", "bundle", C14170v8.h.f104159W, "value", "", "m", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;)V", CampaignEx.JSON_KEY_AD_K, "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/String;", "l", "(Ljava/lang/String;)Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/String;", "name", "navigation-common_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class UNKNOWN extends NavType<String> {

    /* JADX INFO: renamed from: t */
    public static final UNKNOWN f46130t = new UNKNOWN();

    private UNKNOWN() {
        super(false);
    }

    @Override // androidx.p507navigation.NavType
    /* JADX INFO: renamed from: b */
    public String getName() {
        return "unknown";
    }

    @Override // androidx.p507navigation.NavType
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public String mo38855a(Bundle bundle, String key) {
        Intrinsics.m151744j(bundle, "bundle");
        Intrinsics.m151744j(key, "key");
        return null;
    }

    @Override // androidx.p507navigation.NavType
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public String mo38958l(String value) {
        Intrinsics.m151744j(value, "value");
        return "null";
    }

    @Override // androidx.p507navigation.NavType
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void mo38862h(Bundle bundle, String key, String value) {
        Intrinsics.m151744j(bundle, "bundle");
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(value, "value");
    }
}
