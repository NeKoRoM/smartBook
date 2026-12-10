package com.kursx.smartbook.shared.model;

import com.google.gson.annotations.SerializedName;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u001e\u0018\u0000 &2\u00020\u0001:\u00017BO\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u001c\b\u0002\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0000\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\u0000\u0018\u0001`\t¢\u0006\u0004\b\u000b\u0010\fB\u0019\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR(\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0005\u0010\u001e\u0012\u0004\b\"\u0010#\u001a\u0004\b\u001f\u0010\u0012\"\u0004\b \u0010!R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b$\u0010\u0012\"\u0004\b%\u0010!R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b&\u0010'\"\u0004\b(\u0010\u001cR6\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0000\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\u0000\u0018\u0001`\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u0010.\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010\u001d\u001a\u0004\b/\u0010'\"\u0004\b0\u0010\u001cR$\u00101\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106¨\u00068"}, m150671d2 = {"Lcom/kursx/smartbook/shared/model/ChapterConfig;", "", "", "chapterName", "", "paragraphsSize", "wordsCount", "chapterDescription", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "chapters", "<init>", "(Ljava/lang/String;IILjava/lang/String;Ljava/util/ArrayList;)V", "Lcom/kursx/smartbook/shared/model/Chapter;", "chapter", C14170v8.h.f104147L, "(Lcom/kursx/smartbook/shared/model/Chapter;I)V", TtmlNode.TAG_P, "()I", "", "h", "()Z", "f", "(I)Lcom/kursx/smartbook/shared/model/ChapterConfig;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)Ljava/lang/String;", "", "j", "(Ljava/lang/String;)V", "Ljava/lang/String;", "I", "e", "m", "(I)V", "getParagraphsSize$annotations", "()V", "g", "o", "a", "()Ljava/lang/String;", "i", "Ljava/util/ArrayList;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/util/ArrayList;", "l", "(Ljava/util/ArrayList;)V", "chapterPath", "c", CampaignEx.JSON_KEY_AD_K, "symbols", "Ljava/lang/Integer;", "getSymbols", "()Ljava/lang/Integer;", C13832nb.f102296q, "(Ljava/lang/Integer;)V", "Companion", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ChapterConfig {

    @SerializedName("chapterDescription")
    @Nullable
    private String chapterDescription;

    @SerializedName("chapterName")
    @NotNull
    private String chapterName;

    @SerializedName("chapterPath")
    @Nullable
    private String chapterPath;

    @SerializedName("chapters")
    @Nullable
    private ArrayList<ChapterConfig> chapters;

    @SerializedName("paragraphsSize")
    private int paragraphsSize;

    @SerializedName("symbols")
    @Nullable
    private Integer symbols;

    @SerializedName("words_count")
    private int wordsCount;

    public ChapterConfig() {
        this(null, 0, 0, null, null, 31, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChapterConfig(Chapter chapter, int i3) {
        this(null, 0, 0, null, null, 31, null);
        Intrinsics.m151744j(chapter, "chapter");
        this.chapterName = chapter.m108836b(i3);
        this.chapterDescription = chapter.m108835a();
        int i4 = 0;
        if (chapter.m108840f()) {
            this.chapters = new ArrayList<>();
        } else {
            ArrayList arrayListM108837c = chapter.m108837c();
            Intrinsics.m151741g(arrayListM108837c);
            this.paragraphsSize = arrayListM108837c.size();
            ArrayList arrayListM108837c2 = chapter.m108837c();
            Intrinsics.m151741g(arrayListM108837c2);
            Iterator it = arrayListM108837c2.iterator();
            int length = 0;
            while (it.hasNext()) {
                length += ((SbParagraph) it.next()).m108882a().length();
            }
            this.symbols = Integer.valueOf(length);
        }
        for (Chapter chapter2 : chapter.m108839e()) {
            i4++;
            ArrayList<ChapterConfig> arrayList = this.chapters;
            Intrinsics.m151741g(arrayList);
            arrayList.add(new ChapterConfig(chapter2, i4));
        }
    }

    public ChapterConfig(String chapterName, int i3, int i4, String str, ArrayList arrayList) {
        Intrinsics.m151744j(chapterName, "chapterName");
        this.chapterName = chapterName;
        this.paragraphsSize = i3;
        this.wordsCount = i4;
        this.chapterDescription = str;
        this.chapters = arrayList;
        this.symbols = 0;
    }

    public /* synthetic */ ChapterConfig(String str, int i3, int i4, String str2, ArrayList arrayList, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? "" : str, (i5 & 2) != 0 ? 0 : i3, (i5 & 4) == 0 ? i4 : 0, (i5 & 8) != 0 ? null : str2, (i5 & 16) != 0 ? null : arrayList);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getChapterDescription() {
        return this.chapterDescription;
    }

    /* JADX INFO: renamed from: b */
    public final String m108842b(int position) {
        String strValueOf = this.chapterName;
        if (strValueOf.length() == 0) {
            strValueOf = String.valueOf(position + 1);
        }
        String str = strValueOf;
        return StringsKt.m158007W(str, "#", false, 2, null) ? (String) StringsKt.m157995O0(str, new String[]{"#"}, false, 0, 6, null).get(1) : str;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getChapterPath() {
        return this.chapterPath;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final ArrayList getChapters() {
        return this.chapters;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getParagraphsSize() {
        return this.paragraphsSize;
    }

    /* JADX INFO: renamed from: f */
    public final ChapterConfig m108846f(int position) {
        ArrayList<ChapterConfig> arrayList = this.chapters;
        Intrinsics.m151741g(arrayList);
        ChapterConfig chapterConfig = arrayList.get(position);
        Intrinsics.m151743i(chapterConfig, "get(...)");
        return chapterConfig;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getWordsCount() {
        return this.wordsCount;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m108848h() {
        ArrayList<ChapterConfig> arrayList = this.chapters;
        if (arrayList != null) {
            Intrinsics.m151741g(arrayList);
            if (!arrayList.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public final void m108849i(String str) {
        this.chapterDescription = str;
    }

    /* JADX INFO: renamed from: j */
    public final void m108850j(String chapterName) {
        Intrinsics.m151744j(chapterName, "chapterName");
        this.chapterName = chapterName;
    }

    /* JADX INFO: renamed from: k */
    public final void m108851k(String str) {
        this.chapterPath = str;
    }

    /* JADX INFO: renamed from: l */
    public final void m108852l(ArrayList arrayList) {
        this.chapters = arrayList;
    }

    /* JADX INFO: renamed from: m */
    public final void m108853m(int i3) {
        this.paragraphsSize = i3;
    }

    /* JADX INFO: renamed from: n */
    public final void m108854n(Integer num) {
        this.symbols = num;
    }

    /* JADX INFO: renamed from: o */
    public final void m108855o(int i3) {
        this.wordsCount = i3;
    }

    /* JADX INFO: renamed from: p */
    public final int m108856p() {
        Integer num = this.symbols;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }
}
