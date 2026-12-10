package com.kursx.smartbook.news;

import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.shared.RegionManagerImpl;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010!¨\u0006\""}, m150671d2 = {"Lcom/kursx/smartbook/news/InnovationItem;", "", "", "text", "Lcom/kursx/smartbook/news/Update;", "update", "", "", "urls", "<init>", "(ILcom/kursx/smartbook/news/Update;Ljava/util/Map;)V", "Lcom/kursx/smartbook/news/UpdatesPrefs;", "prefs", "", "c", "(Lcom/kursx/smartbook/news/UpdatesPrefs;)Z", "Lcom/kursx/smartbook/prefs/Preferences;", "Lcom/kursx/smartbook/shared/RegionManagerImpl;", "regionManager", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/RegionManagerImpl;)Ljava/lang/String;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/news/Update;", "()Lcom/kursx/smartbook/news/Update;", "Ljava/util/Map;", "news_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final /* data */ class InnovationItem {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final int text;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final Update update;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final Map urls;

    public InnovationItem(int i3, Update update, Map urls) {
        Intrinsics.m151744j(update, "update");
        Intrinsics.m151744j(urls, "urls");
        this.text = i3;
        this.update = update;
        this.urls = urls;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Update getUpdate() {
        return this.update;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m104128c(UpdatesPrefs prefs) {
        Intrinsics.m151744j(prefs, "prefs");
        return !prefs.m104163a(this.update.getValue());
    }

    /* JADX INFO: renamed from: d */
    public final String m104129d(Preferences prefs, RegionManagerImpl regionManager) {
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(regionManager, "regionManager");
        if (Intrinsics.m151739e(prefs.m104958u(SBKey.SOCIAL_NETWORK.f112722c), "x")) {
            return (String) this.urls.get("x");
        }
        return regionManager.m108433o() ? (String) this.urls.get("tg_ru") : (String) this.urls.get("tg_en");
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InnovationItem)) {
            return false;
        }
        InnovationItem innovationItem = (InnovationItem) other;
        return this.text == innovationItem.text && this.update == innovationItem.update && Intrinsics.m151739e(this.urls, innovationItem.urls);
    }

    public int hashCode() {
        return (((this.text * 31) + this.update.hashCode()) * 31) + this.urls.hashCode();
    }

    public String toString() {
        return "InnovationItem(text=" + this.text + ", update=" + this.update + ", urls=" + this.urls + ")";
    }
}
