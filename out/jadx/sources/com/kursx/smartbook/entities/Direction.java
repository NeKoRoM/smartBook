package com.kursx.smartbook.entities;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\n¨\u0006\u0016"}, m150671d2 = {"Lcom/kursx/smartbook/entities/Direction;", "", "", "value", "<init>", "(Ljava/lang/String;)V", "from", "to", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Ljava/lang/String;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "entities_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class Direction {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String value;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String from;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final String to;

    public Direction(String value) {
        Intrinsics.m151744j(value, "value");
        this.value = value;
        this.from = (String) StringsKt.m157995O0(value, new String[]{"-"}, false, 0, 6, null).get(0);
        this.to = (String) StringsKt.m157995O0(value, new String[]{"-"}, false, 0, 6, null).get(1);
    }

    public Direction(String from, String to) {
        Intrinsics.m151744j(from, "from");
        Intrinsics.m151744j(to, "to");
        this.from = from;
        this.to = to;
        this.value = from + "-" + to;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getFrom() {
        return this.from;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getTo() {
        return this.to;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other instanceof Direction) {
            return Intrinsics.m151739e(this.value, ((Direction) other).value);
        }
        return false;
    }

    public int hashCode() {
        return this.value.hashCode();
    }

    public String toString() {
        return this.value;
    }
}
