package com.kursx.smartbook.shared.dto;

import com.json.mediationsdk.IronSourceSegment;
import com.kursx.smartbook.common.StringUtil;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0018\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0017\u001a\u0004\b\u0018\u0010\u0015R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0015R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001d\u001a\u0004\b \u0010\u001fR\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001d\u001a\u0004\b!\u0010\u001fR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u001b\u0010$¨\u0006%"}, m150671d2 = {"Lcom/kursx/smartbook/shared/dto/TranslationDto;", "", "", "text", "pos", IronSourceSegment.GENDER, "", "Lcom/kursx/smartbook/shared/dto/SynonymDto;", "syn", "Lcom/kursx/smartbook/shared/dto/MeanDto;", "mean", "Lcom/kursx/smartbook/shared/dto/ExampleDto;", "ex", "", "frequency", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;)V", "divider", "a", "(Ljava/lang/String;)Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/lang/String;", "e", "Ljava/lang/String;", "f", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getPos", "c", "getGen", "Ljava/util/List;", "getSyn", "()Ljava/util/List;", "getMean", "getEx", "g", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class TranslationDto {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String text;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String pos;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final String gen;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final List syn;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final List mean;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final List ex;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Integer frequency;

    public TranslationDto(String text, String str, String str2, List list, List list2, List list3, Integer num) {
        Intrinsics.m151744j(text, "text");
        this.text = text;
        this.pos = str;
        this.gen = str2;
        this.syn = list;
        this.mean = list2;
        this.ex = list3;
        this.frequency = num;
    }

    public /* synthetic */ TranslationDto(String str, String str2, String str3, List list, List list2, List list3, Integer num, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? null : str2, (i3 & 4) != 0 ? null : str3, (i3 & 8) != 0 ? null : list, (i3 & 16) != 0 ? null : list2, (i3 & 32) != 0 ? null : list3, (i3 & 64) == 0 ? num : null);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ String m108654b(TranslationDto translationDto, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = "\n";
        }
        return translationDto.m108655a(str);
    }

    /* JADX INFO: renamed from: a */
    public final String m108655a(String divider) {
        Intrinsics.m151744j(divider, "divider");
        if (this.ex == null) {
            return "";
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = this.ex.iterator();
        while (it.hasNext()) {
            arrayList.add(StringExtensionsKt.m108767f(((ExampleDto) it.next()).getSource()));
        }
        return StringUtil.f107087a.m101060c(arrayList, divider);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Integer getFrequency() {
        return this.frequency;
    }

    /* JADX INFO: renamed from: d */
    public final String m108657d() {
        if (this.mean == null) {
            return "";
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = this.mean.iterator();
        while (it.hasNext()) {
            arrayList.add(((MeanDto) it.next()).getText());
        }
        return "(" + StringUtil.f107087a.m101060c(arrayList, ", ") + ")";
    }

    /* JADX INFO: renamed from: e */
    public final String m108658e() {
        if (this.syn == null) {
            return "";
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = this.syn.iterator();
        while (it.hasNext()) {
            arrayList.add(((SynonymDto) it.next()).getText());
        }
        return StringUtil.f107087a.m101060c(arrayList, ", ");
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getText() {
        return this.text;
    }
}
