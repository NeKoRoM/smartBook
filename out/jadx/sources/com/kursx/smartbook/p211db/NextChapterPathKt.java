package com.kursx.smartbook.p211db;

import com.kursx.smartbook.common.StringUtil;
import com.kursx.smartbook.p211db.book.ChapterModel;
import com.kursx.smartbook.shared.model.ChapterConfig;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0004\u001a\u001d\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0005¨\u0006\u0007"}, m150671d2 = {"Lcom/kursx/smartbook/db/book/ChapterModel;", "chapterModel", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/kursx/smartbook/db/book/ChapterModel;)Ljava/util/List;", "a", "db_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class NextChapterPathKt {
    /* JADX INFO: renamed from: a */
    public static final List m101371a(ChapterModel chapterModel) {
        String chapterPath;
        Intrinsics.m151744j(chapterModel, "chapterModel");
        ArrayList arrayListM108830c = chapterModel.getBookEntity().m101703f().m108830c();
        Iterator it = arrayListM108830c.iterator();
        int i3 = 0;
        while (true) {
            if (!it.hasNext()) {
                i3 = -1;
                break;
            }
            if (Intrinsics.m151739e(((ChapterConfig) it.next()).getChapterPath(), chapterModel.getBookmark().getChapterPath())) {
                break;
            }
            i3++;
        }
        StringUtil stringUtil = StringUtil.f107087a;
        ChapterConfig chapterConfig = (ChapterConfig) CollectionsKt.m151154x0(arrayListM108830c, i3 + 1);
        if (chapterConfig == null || (chapterPath = chapterConfig.getChapterPath()) == null) {
            return null;
        }
        return stringUtil.m101067j(chapterPath);
    }

    /* JADX INFO: renamed from: b */
    public static final List m101372b(ChapterModel chapterModel) {
        String chapterPath;
        Intrinsics.m151744j(chapterModel, "chapterModel");
        ChapterConfig chapterConfigM101700d = chapterModel.getBookEntity().m101700d(chapterModel.getBookmark().m101751d());
        ArrayList arrayListM108830c = chapterModel.getBookEntity().m101703f().m108830c();
        Iterator it = arrayListM108830c.iterator();
        int i3 = 0;
        while (true) {
            if (!it.hasNext()) {
                i3 = -1;
                break;
            }
            if (Intrinsics.m151739e(((ChapterConfig) it.next()).getChapterPath(), chapterConfigM101700d.getChapterPath())) {
                break;
            }
            i3++;
        }
        StringUtil stringUtil = StringUtil.f107087a;
        ChapterConfig chapterConfig = (ChapterConfig) CollectionsKt.m151154x0(arrayListM108830c, i3 - 1);
        if (chapterConfig == null || (chapterPath = chapterConfig.getChapterPath()) == null) {
            return null;
        }
        return stringUtil.m101067j(chapterPath);
    }
}
