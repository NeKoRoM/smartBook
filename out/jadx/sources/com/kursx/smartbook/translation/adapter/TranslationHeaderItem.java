package com.kursx.smartbook.translation.adapter;

import com.json.mediationsdk.IronSourceSegment;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\u000eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001a\u0010\u000eR'\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\u001d0\u001cj\b\u0012\u0004\u0012\u00020\u001d`\u001e8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001f\u001a\u0004\b\u0018\u0010 ¨\u0006\""}, m150671d2 = {"Lcom/kursx/smartbook/translation/adapter/TranslationHeaderItem;", "Lcom/kursx/smartbook/translation/adapter/HeaderItem;", "", "text", "pos", IronSourceSegment.GENDER, "fl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "", "a", "()Ljava/util/List;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "f", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "e", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/ArrayList;", "Lcom/kursx/smartbook/translation/adapter/BodyItem;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "()Ljava/util/ArrayList;", "body", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final /* data */ class TranslationHeaderItem implements HeaderItem {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String text;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final String pos;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final String gen;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final String fl;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final ArrayList body;

    public TranslationHeaderItem(String text, String str, String str2, String str3) {
        Intrinsics.m151744j(text, "text");
        this.text = text;
        this.pos = str;
        this.gen = str2;
        this.fl = str3;
        this.body = new ArrayList();
    }

    public /* synthetic */ TranslationHeaderItem(String str, String str2, String str3, String str4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? null : str2, (i3 & 4) != 0 ? null : str3, (i3 & 8) != 0 ? null : str4);
    }

    @Override // com.kursx.smartbook.translation.adapter.HeaderItem
    /* JADX INFO: renamed from: a */
    public List mo110186a() {
        return CollectionsKt.m151106T0(CollectionsKt.m151036h(this), this.body);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final ArrayList getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getFl() {
        return this.fl;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getGen() {
        return this.gen;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getPos() {
        return this.pos;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TranslationHeaderItem)) {
            return false;
        }
        TranslationHeaderItem translationHeaderItem = (TranslationHeaderItem) other;
        return Intrinsics.m151739e(this.text, translationHeaderItem.text) && Intrinsics.m151739e(this.pos, translationHeaderItem.pos) && Intrinsics.m151739e(this.gen, translationHeaderItem.gen) && Intrinsics.m151739e(this.fl, translationHeaderItem.fl);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        String str = this.pos;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.gen;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.fl;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "TranslationHeaderItem(text=" + this.text + ", pos=" + this.pos + ", gen=" + this.gen + ", fl=" + this.fl + ")";
    }
}
