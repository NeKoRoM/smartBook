package com.yandex.div.core.view2.items;

import android.util.DisplayMetrics;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.view2.divs.BaseDivViewExtensionsKt;
import com.yandex.div.internal.Assert;
import com.yandex.div.internal.KAssert;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000 \u00072\u00020\u0001:\u0003\r\u000e\u000fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f\u0082\u0001\u0002\u0010\u0011¨\u0006\u0012"}, m150671d2 = {"Lcom/yandex/div/core/view2/items/OverflowItemStrategy;", "", "", "itemCount", "<init>", "(I)V", "step", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "c", "a", "I", "Clamp", "Companion", "Ring", "Lcom/yandex/div/core/view2/items/OverflowItemStrategy$Clamp;", "Lcom/yandex/div/core/view2/items/OverflowItemStrategy$Ring;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public abstract class OverflowItemStrategy {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int itemCount;

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m150671d2 = {"Lcom/yandex/div/core/view2/items/OverflowItemStrategy$Clamp;", "Lcom/yandex/div/core/view2/items/OverflowItemStrategy;", "", "currentItem", "itemCount", "scrollRange", "scrollOffset", "Landroid/util/DisplayMetrics;", "metrics", "<init>", "(IIIILandroid/util/DisplayMetrics;)V", "step", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "c", "I", "e", "f", "g", "Landroid/util/DisplayMetrics;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @SourceDebugExtension
    public static final class Clamp extends OverflowItemStrategy {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final int currentItem;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final int itemCount;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final int scrollRange;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final int scrollOffset;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final DisplayMetrics metrics;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Clamp(int i3, int i4, int i5, int i6, DisplayMetrics metrics) {
            super(i4, null);
            Intrinsics.m151744j(metrics, "metrics");
            this.currentItem = i3;
            this.itemCount = i4;
            this.scrollRange = i5;
            this.scrollOffset = i6;
            this.metrics = metrics;
        }

        @Override // com.yandex.div.core.view2.items.OverflowItemStrategy
        /* JADX INFO: renamed from: b */
        public int mo122478b(int step) {
            if (((OverflowItemStrategy) this).itemCount <= 0) {
                return -1;
            }
            return Math.min(this.currentItem + step, this.itemCount - 1);
        }

        @Override // com.yandex.div.core.view2.items.OverflowItemStrategy
        /* JADX INFO: renamed from: c */
        public int mo122479c(int step) {
            return Math.min(Math.max(0, this.scrollOffset + BaseDivViewExtensionsKt.m121327I(Integer.valueOf(step), this.metrics)), this.scrollRange);
        }

        @Override // com.yandex.div.core.view2.items.OverflowItemStrategy
        /* JADX INFO: renamed from: d */
        public int mo122480d(int step) {
            if (((OverflowItemStrategy) this).itemCount <= 0) {
                return -1;
            }
            return Math.max(0, this.currentItem - step);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\u000e\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"Lcom/yandex/div/core/view2/items/OverflowItemStrategy$Companion;", "", "<init>", "()V", "", "overflow", "", "currentItem", "itemCount", "scrollRange", "scrollOffset", "Landroid/util/DisplayMetrics;", "metrics", "Lcom/yandex/div/core/view2/items/OverflowItemStrategy;", "a", "(Ljava/lang/String;IIIILandroid/util/DisplayMetrics;)Lcom/yandex/div/core/view2/items/OverflowItemStrategy;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final OverflowItemStrategy m122481a(String overflow, int currentItem, int itemCount, int scrollRange, int scrollOffset, DisplayMetrics metrics) {
            Intrinsics.m151744j(metrics, "metrics");
            if (overflow == null ? true : Intrinsics.m151739e(overflow, "clamp")) {
                return new Clamp(currentItem, itemCount, scrollRange, scrollOffset, metrics);
            }
            if (Intrinsics.m151739e(overflow, "ring")) {
                return new Ring(currentItem, itemCount, scrollRange, scrollOffset, metrics);
            }
            KAssert kAssert = KAssert.f135472a;
            if (Assert.m123228q()) {
                Assert.m123222k("Unsupported overflow " + overflow);
            }
            return new Clamp(currentItem, itemCount, scrollRange, scrollOffset, metrics);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m150671d2 = {"Lcom/yandex/div/core/view2/items/OverflowItemStrategy$Ring;", "Lcom/yandex/div/core/view2/items/OverflowItemStrategy;", "", "currentItem", "itemCount", "scrollRange", "scrollOffset", "Landroid/util/DisplayMetrics;", "metrics", "<init>", "(IIIILandroid/util/DisplayMetrics;)V", "step", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "c", "I", "e", "f", "g", "Landroid/util/DisplayMetrics;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @SourceDebugExtension
    public static final class Ring extends OverflowItemStrategy {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final int currentItem;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final int itemCount;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final int scrollRange;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final int scrollOffset;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final DisplayMetrics metrics;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Ring(int i3, int i4, int i5, int i6, DisplayMetrics metrics) {
            super(i4, null);
            Intrinsics.m151744j(metrics, "metrics");
            this.currentItem = i3;
            this.itemCount = i4;
            this.scrollRange = i5;
            this.scrollOffset = i6;
            this.metrics = metrics;
        }

        @Override // com.yandex.div.core.view2.items.OverflowItemStrategy
        /* JADX INFO: renamed from: b */
        public int mo122478b(int step) {
            if (((OverflowItemStrategy) this).itemCount <= 0) {
                return -1;
            }
            return (this.currentItem + step) % this.itemCount;
        }

        @Override // com.yandex.div.core.view2.items.OverflowItemStrategy
        /* JADX INFO: renamed from: c */
        public int mo122479c(int step) {
            int iM121327I = this.scrollOffset + BaseDivViewExtensionsKt.m121327I(Integer.valueOf(step), this.metrics);
            int i3 = this.scrollRange;
            int i4 = iM121327I % i3;
            return i4 < 0 ? i4 + i3 : i4;
        }

        @Override // com.yandex.div.core.view2.items.OverflowItemStrategy
        /* JADX INFO: renamed from: d */
        public int mo122480d(int step) {
            if (((OverflowItemStrategy) this).itemCount <= 0) {
                return -1;
            }
            int i3 = this.currentItem - step;
            int i4 = this.itemCount;
            int i5 = i3 % i4;
            return (i4 & (((i5 ^ i4) & ((-i5) | i5)) >> 31)) + i5;
        }
    }

    private OverflowItemStrategy(int i3) {
        this.itemCount = i3;
    }

    public /* synthetic */ OverflowItemStrategy(int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i3);
    }

    /* JADX INFO: renamed from: b */
    public abstract int mo122478b(int step);

    /* JADX INFO: renamed from: c */
    public abstract int mo122479c(int step);

    /* JADX INFO: renamed from: d */
    public abstract int mo122480d(int step);
}
