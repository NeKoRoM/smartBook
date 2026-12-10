package com.kursx.smartbook.shared.model;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J5\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u00030\nj\b\u0012\u0004\u0012\u00020\u0003`\u000b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rJ3\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00022\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00022\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\u00020\u00032\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00030\nj\b\u0012\u0004\u0012\u00020\u0003`\u000b¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u000e¢\u0006\u0004\b\u0018\u0010\u0017J\u001d\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u00030\nj\b\u0012\u0004\u0012\u00020\u0003`\u000b¢\u0006\u0004\b\u0019\u0010\u0015J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001e¨\u0006\u001f"}, m150671d2 = {"Lcom/kursx/smartbook/shared/model/BookConfig;", "", "", "Lcom/kursx/smartbook/shared/model/ChapterConfig;", "chapters", "<init>", "(Ljava/util/List;)V", "chaptersConfigs", "", "path", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/util/List;Ljava/lang/String;)Ljava/util/ArrayList;", "", "a", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "chaptersPath", "e", "(Ljava/util/List;)Lcom/kursx/smartbook/shared/model/ChapterConfig;", "f", "()Ljava/util/ArrayList;", "g", "()I", "h", "c", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class BookConfig {

    @SerializedName("chapters")
    @NotNull
    private final List<ChapterConfig> chapters;

    public BookConfig(List chapters) {
        Intrinsics.m151744j(chapters, "chapters");
        this.chapters = chapters;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ List m108827b(BookConfig bookConfig, List list, List list2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            list = CollectionsKt.m151042n();
        }
        if ((i3 & 2) != 0) {
            list2 = bookConfig.chapters;
        }
        return bookConfig.m108829a(list, list2);
    }

    /* JADX INFO: renamed from: d */
    private final ArrayList m108828d(List chaptersConfigs, String path) {
        ArrayList arrayList = new ArrayList();
        Iterator it = chaptersConfigs.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            int i4 = i3 + 1;
            ChapterConfig chapterConfig = (ChapterConfig) it.next();
            if (chapterConfig.m108848h()) {
                ArrayList arrayListM108844d = chapterConfig.getChapters();
                Intrinsics.m151741g(arrayListM108844d);
                arrayList.addAll(m108828d(arrayListM108844d, path + i3 + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH));
            } else {
                chapterConfig.m108851k(path + i3);
                arrayList.add(chapterConfig);
            }
            i3 = i4;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final List m108829a(List path, List chapters) {
        Intrinsics.m151744j(path, "path");
        Intrinsics.m151744j(chapters, "chapters");
        if (chapters.isEmpty()) {
            return CollectionsKt.m151042n();
        }
        ArrayList arrayListM108844d = ((ChapterConfig) CollectionsKt.m151148u0(chapters)).getChapters();
        return (arrayListM108844d == null || arrayListM108844d.isEmpty()) ? CollectionsKt.m151107U0(path, 0) : m108829a(CollectionsKt.m151107U0(path, 0), arrayListM108844d);
    }

    /* JADX INFO: renamed from: c */
    public final ArrayList m108830c() {
        return m108828d(this.chapters, "");
    }

    /* JADX INFO: renamed from: e */
    public final ChapterConfig m108831e(List chaptersPath) {
        Intrinsics.m151744j(chaptersPath, "chaptersPath");
        ChapterConfig chapterConfigM108846f = this.chapters.get(((Number) chaptersPath.get(0)).intValue());
        int size = chaptersPath.size();
        for (int i3 = 1; i3 < size; i3++) {
            chapterConfigM108846f = chapterConfigM108846f.m108846f(((Number) chaptersPath.get(i3)).intValue());
        }
        return chapterConfigM108846f;
    }

    public boolean equals(Object other) {
        return other != null && (other instanceof BookConfig) && Intrinsics.m151739e(new Gson().m87090v(this), new Gson().m87090v(other));
    }

    /* JADX INFO: renamed from: f */
    public final ArrayList m108832f() {
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        for (ChapterConfig chapterConfig : this.chapters) {
            chapterConfig.m108851k(String.valueOf(i3));
            arrayList.add(chapterConfig);
            i3++;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public final int m108833g() {
        Iterator it = m108830c().iterator();
        int iM108847g = 0;
        while (it.hasNext()) {
            iM108847g += ((ChapterConfig) it.next()).getWordsCount();
        }
        return iM108847g;
    }

    /* JADX INFO: renamed from: h */
    public final int m108834h() {
        Iterator it = m108830c().iterator();
        int iM108856p = 0;
        while (it.hasNext()) {
            iM108856p += ((ChapterConfig) it.next()).m108856p();
        }
        return iM108856p;
    }
}
