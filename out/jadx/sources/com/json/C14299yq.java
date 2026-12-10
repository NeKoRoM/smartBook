package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.yq */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0006\u0010\u0003\u001a\u00020\u0002J\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006R\u001c\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\tR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u0010"}, m150671d2 = {"Lcom/ironsource/yq;", "", "", "a", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "url", "", "Ljava/util/List;", "storeUrls", "c", "Z", "withSecureCheck", "<init>", "(Ljava/lang/String;Ljava/util/List;Z)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C14299yq {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private final String url;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private final List<String> storeUrls;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final boolean withSecureCheck;

    public C14299yq(@Nullable String str, @Nullable List<String> list, boolean z2) {
        this.url = str;
        this.storeUrls = list;
        this.withSecureCheck = z2;
    }

    public /* synthetic */ C14299yq(String str, List list, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, (i3 & 4) != 0 ? false : z2);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m99087a() {
        if (this.withSecureCheck) {
            List<String> list = this.storeUrls;
            if (list != null && !list.isEmpty()) {
                for (String str : list) {
                    String str2 = this.url;
                    if (str2 != null && StringsKt.m157971R(str2, str, false, 2, null)) {
                        return true;
                    }
                }
            }
        } else {
            List<String> list2 = this.storeUrls;
            if (list2 != null && !list2.isEmpty()) {
                for (String str3 : list2) {
                    String str4 = this.url;
                    if (str4 != null && StringsKt.m158007W(str4, str3, false, 2, null)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getUrl() {
        return this.url;
    }
}
