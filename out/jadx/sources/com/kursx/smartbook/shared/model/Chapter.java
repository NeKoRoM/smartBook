package com.kursx.smartbook.shared.model;

import com.google.gson.annotations.SerializedName;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR6\u0010\u0014\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011j\n\u0012\u0004\u0012\u00020\u0012\u0018\u0001`\u00138F@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R*\u0010\u001a\u001a\u0016\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0011j\n\u0012\u0004\u0012\u00020\u0000\u0018\u0001`\u00138\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0015R!\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u00000\u0011j\b\u0012\u0004\u0012\u00020\u0000`\u00138F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0017¨\u0006\u001d"}, m150671d2 = {"Lcom/kursx/smartbook/shared/model/Chapter;", "", "", "f", "()Z", "", C14170v8.h.f104147L, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(I)Lcom/kursx/smartbook/shared/model/Chapter;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)Ljava/lang/String;", "a", "()Ljava/lang/String;", "chapterName", "Ljava/lang/String;", "chapterDescription", "Ljava/util/ArrayList;", "Lcom/kursx/smartbook/shared/model/SbParagraph;", "Lkotlin/collections/ArrayList;", "sbParagraphs", "Ljava/util/ArrayList;", "c", "()Ljava/util/ArrayList;", "setSbParagraphs", "(Ljava/util/ArrayList;)V", "chapters", "e", "subChapters", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class Chapter {

    @SerializedName("chapterDescription")
    @Nullable
    private String chapterDescription;

    @SerializedName("chapterName")
    @Nullable
    private String chapterName;

    @SerializedName("chapters")
    @Nullable
    private ArrayList<Chapter> chapters;

    @SerializedName("paragraphs")
    @Nullable
    private ArrayList<SbParagraph> sbParagraphs;

    /* JADX INFO: renamed from: a */
    public final String m108835a() {
        String str = this.chapterDescription;
        if (str == null) {
            return "";
        }
        Intrinsics.m151741g(str);
        return str;
    }

    /* JADX INFO: renamed from: b */
    public final String m108836b(int position) {
        String strValueOf;
        String str = this.chapterName;
        if (str == null || str.length() == 0) {
            strValueOf = String.valueOf(position + 1);
        } else {
            strValueOf = this.chapterName;
            Intrinsics.m151741g(strValueOf);
        }
        String str2 = strValueOf;
        return StringsKt.m158007W(str2, "#", false, 2, null) ? (String) StringsKt.m157995O0(str2, new String[]{"#"}, false, 0, 6, null).get(1) : str2;
    }

    /* JADX INFO: renamed from: c */
    public final ArrayList m108837c() {
        ArrayList<SbParagraph> arrayList = this.sbParagraphs;
        return arrayList == null ? new ArrayList() : arrayList;
    }

    /* JADX INFO: renamed from: d */
    public final Chapter m108838d(int position) {
        ArrayList<Chapter> arrayList = this.chapters;
        if (arrayList != null) {
            return (Chapter) CollectionsKt.m151154x0(arrayList, position);
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final ArrayList m108839e() {
        ArrayList<Chapter> arrayList = this.chapters;
        if (arrayList == null) {
            return new ArrayList();
        }
        Intrinsics.m151741g(arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m108840f() {
        ArrayList<Chapter> arrayList = this.chapters;
        if (arrayList != null) {
            Intrinsics.m151741g(arrayList);
            if (!arrayList.isEmpty()) {
                return true;
            }
        }
        return false;
    }
}
