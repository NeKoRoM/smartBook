package com.kursx.smartbook.shared.dto;

import com.json.mediationsdk.IronSourceSegment;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\b\r\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0010\u001a\u0004\b\u0018\u0010\u0012R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0010\u001a\u0004\b\u0019\u0010\u0012R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0017\u0010\u0012¨\u0006\u001a"}, m150671d2 = {"Lcom/kursx/smartbook/shared/dto/TranslationVariantDto;", "", "", "text", "", "Lcom/kursx/smartbook/shared/dto/TranslationDto;", "tr", "partOfSpeech", "transcription", "fl", IronSourceSegment.GENDER, "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "a", "()Ljava/util/Set;", "Ljava/lang/String;", "e", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "f", "()Ljava/util/List;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "g", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TranslationVariantDto {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String text;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final List tr;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final String partOfSpeech;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final String transcription;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final String fl;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final String gen;

    public TranslationVariantDto(String text, List tr, String str, String str2, String str3, String str4) {
        Intrinsics.m151744j(text, "text");
        Intrinsics.m151744j(tr, "tr");
        this.text = text;
        this.tr = tr;
        this.partOfSpeech = str;
        this.transcription = str2;
        this.fl = str3;
        this.gen = str4;
    }

    public /* synthetic */ TranslationVariantDto(String str, List list, String str2, String str3, String str4, String str5, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, (i3 & 4) != 0 ? null : str2, (i3 & 8) != 0 ? null : str3, (i3 & 16) != 0 ? null : str4, (i3 & 32) != 0 ? null : str5);
    }

    /* JADX INFO: renamed from: a */
    public final Set m108660a() {
        Integer num;
        Iterator it = this.tr.iterator();
        if (it.hasNext()) {
            Integer frequency = ((TranslationDto) it.next()).getFrequency();
            Integer numValueOf = Integer.valueOf(frequency != null ? frequency.intValue() : 0);
            while (it.hasNext()) {
                Integer frequency2 = ((TranslationDto) it.next()).getFrequency();
                Integer numValueOf2 = Integer.valueOf(frequency2 != null ? frequency2.intValue() : 0);
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
            num = numValueOf;
        } else {
            num = null;
        }
        int iIntValue = num != null ? num.intValue() : 0;
        if (iIntValue <= 0) {
            return SetsKt.m151242e();
        }
        List list = this.tr;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Integer frequency3 = ((TranslationDto) obj).getFrequency();
            if ((frequency3 != null ? frequency3.intValue() : 0) == iIntValue) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((TranslationDto) it2.next()).getText());
        }
        return CollectionsKt.m151147t1(arrayList2);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getFl() {
        return this.fl;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getGen() {
        return this.gen;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getPartOfSpeech() {
        return this.partOfSpeech;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final List getTr() {
        return this.tr;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getTranscription() {
        return this.transcription;
    }
}
