package com.arkivanov.essenty.backhandler;

import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001dB/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001a\u0010\u0016¨\u0006\u001e"}, m150671d2 = {"Lcom/arkivanov/essenty/backhandler/BackEvent;", "", "", NotificationCompat.CATEGORY_PROGRESS, "Lcom/arkivanov/essenty/backhandler/BackEvent$SwipeEdge;", "swipeEdge", "touchX", "touchY", "<init>", "(FLcom/arkivanov/essenty/backhandler/BackEvent$SwipeEdge;FF)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "F", "()F", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/arkivanov/essenty/backhandler/BackEvent$SwipeEdge;", "()Lcom/arkivanov/essenty/backhandler/BackEvent$SwipeEdge;", "c", "getTouchX", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "SwipeEdge", "back-handler_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final /* data */ class BackEvent {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final float progress;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final SwipeEdge swipeEdge;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final float touchX;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final float touchY;

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m150671d2 = {"Lcom/arkivanov/essenty/backhandler/BackEvent$SwipeEdge;", "", "<init>", "(Ljava/lang/String;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "back-handler_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public enum SwipeEdge {
        UNKNOWN,
        LEFT,
        RIGHT;


        /* JADX INFO: renamed from: g */
        private static final /* synthetic */ EnumEntries f61758g = EnumEntriesKt.m151454a(m55103a());
    }

    public BackEvent(float f3, SwipeEdge swipeEdge, float f4, float f5) {
        Intrinsics.m151744j(swipeEdge, "swipeEdge");
        this.progress = f3;
        this.swipeEdge = swipeEdge;
        this.touchX = f4;
        this.touchY = f5;
        if (0.0f > f3 || f3 > 1.0f) {
            throw new IllegalArgumentException("The 'progress' argument must be between 0 and 1 (both inclusive)");
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final float getProgress() {
        return this.progress;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final SwipeEdge getSwipeEdge() {
        return this.swipeEdge;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final float getTouchY() {
        return this.touchY;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BackEvent)) {
            return false;
        }
        BackEvent backEvent = (BackEvent) other;
        return Float.compare(this.progress, backEvent.progress) == 0 && this.swipeEdge == backEvent.swipeEdge && Float.compare(this.touchX, backEvent.touchX) == 0 && Float.compare(this.touchY, backEvent.touchY) == 0;
    }

    public int hashCode() {
        return (((((Float.floatToIntBits(this.progress) * 31) + this.swipeEdge.hashCode()) * 31) + Float.floatToIntBits(this.touchX)) * 31) + Float.floatToIntBits(this.touchY);
    }

    public String toString() {
        return "BackEvent(progress=" + this.progress + ", swipeEdge=" + this.swipeEdge + ", touchX=" + this.touchX + ", touchY=" + this.touchY + ')';
    }
}
