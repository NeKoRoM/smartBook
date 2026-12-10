package com.kursx.smartbook.shared.preferences;

import android.graphics.Typeface;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ4\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m150671d2 = {"Lcom/kursx/smartbook/shared/preferences/TextPreferences;", "", "Landroid/graphics/Typeface;", "typeface", "", "color", "", "size", "<init>", "(Landroid/graphics/Typeface;Ljava/lang/Integer;Ljava/lang/Float;)V", "a", "(Landroid/graphics/Typeface;Ljava/lang/Integer;Ljava/lang/Float;)Lcom/kursx/smartbook/shared/preferences/TextPreferences;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroid/graphics/Typeface;", "e", "()Landroid/graphics/Typeface;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/Integer;", "c", "()Ljava/lang/Integer;", "Ljava/lang/Float;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/lang/Float;", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final /* data */ class TextPreferences {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final Typeface typeface;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final Integer color;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final Float size;

    public TextPreferences(Typeface typeface, Integer num, Float f3) {
        this.typeface = typeface;
        this.color = num;
        this.size = f3;
    }

    public /* synthetic */ TextPreferences(Typeface typeface, Integer num, Float f3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : typeface, (i3 & 2) != 0 ? null : num, (i3 & 4) != 0 ? null : f3);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ TextPreferences m108910b(TextPreferences textPreferences, Typeface typeface, Integer num, Float f3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            typeface = textPreferences.typeface;
        }
        if ((i3 & 2) != 0) {
            num = textPreferences.color;
        }
        if ((i3 & 4) != 0) {
            f3 = textPreferences.size;
        }
        return textPreferences.m108911a(typeface, num, f3);
    }

    /* JADX INFO: renamed from: a */
    public final TextPreferences m108911a(Typeface typeface, Integer color, Float size) {
        return new TextPreferences(typeface, color, size);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Integer getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Float getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Typeface getTypeface() {
        return this.typeface;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextPreferences)) {
            return false;
        }
        TextPreferences textPreferences = (TextPreferences) other;
        return Intrinsics.m151739e(this.typeface, textPreferences.typeface) && Intrinsics.m151739e(this.color, textPreferences.color) && Intrinsics.m151739e(this.size, textPreferences.size);
    }

    public int hashCode() {
        Typeface typeface = this.typeface;
        int iHashCode = (typeface == null ? 0 : typeface.hashCode()) * 31;
        Integer num = this.color;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Float f3 = this.size;
        return iHashCode2 + (f3 != null ? f3.hashCode() : 0);
    }

    public String toString() {
        return "TextPreferences(typeface=" + this.typeface + ", color=" + this.color + ", size=" + this.size + ")";
    }
}
