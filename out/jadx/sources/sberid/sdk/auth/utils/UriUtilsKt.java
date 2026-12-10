package sberid.sdk.auth.utils;

import android.net.Uri;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import sberid.sdk.auth.p478di.ComponentHolder;
import sberid.sdk.auth.repo.config.ConfigRepository;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"Landroid/net/Uri;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/net/Uri;)Z", "", "a", "(Ljava/lang/String;)Ljava/lang/String;", "SberIdSDK_release"}, m150672k = 2, m150673mv = {1, 4, 0})
public final class UriUtilsKt {
    /* JADX INFO: renamed from: a */
    public static final String m167420a(String getHost) {
        Intrinsics.m151744j(getHost, "$this$getHost");
        Uri uri = Uri.parse(getHost);
        Intrinsics.m151743i(uri, "Uri.parse(this)");
        return uri.getHost();
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m167421b(Uri isHostWhiteList) {
        ComponentHolder componentHolderM167326a;
        ConfigRepository configRepository;
        Set setM167404e;
        Intrinsics.m151744j(isHostWhiteList, "$this$isHostWhiteList");
        String host = isHostWhiteList.getHost();
        if (host == null || (componentHolderM167326a = ComponentHolder.INSTANCE.m167326a()) == null || (configRepository = componentHolderM167326a.get_configRepository()) == null || (setM167404e = configRepository.m167404e()) == null) {
            return false;
        }
        Iterator it = setM167404e.iterator();
        while (it.hasNext()) {
            if (StringsKt.m157954A(host, (String) it.next(), true)) {
                return true;
            }
        }
        return false;
    }
}
