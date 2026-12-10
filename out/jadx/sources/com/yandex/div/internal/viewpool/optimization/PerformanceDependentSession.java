package com.yandex.div.internal.viewpool.optimization;

import androidx.collection.ArrayMap;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u000f2\u00020\u0001:\u0004\u0012\u0013\u0014\u0015J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH!¢\u0006\u0004\b\u000b\u0010\fR \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000e0\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\u0082\u0001\u0002\u0016\u0017¨\u0006\u0018"}, m150671d2 = {"Lcom/yandex/div/internal/viewpool/optimization/PerformanceDependentSession;", "", "", "viewType", "", "obtainmentDuration", "", "availableViews", "", "isObtainedWithBlock", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;JIZ)V", "", "Lcom/yandex/div/internal/viewpool/optimization/PerformanceDependentSession$ViewObtainmentStatistics;", "a", "()Ljava/util/Map;", "viewObtainmentStatistics", "Companion", "Detailed", "Lightweight", "ViewObtainmentStatistics", "Lcom/yandex/div/internal/viewpool/optimization/PerformanceDependentSession$Detailed;", "Lcom/yandex/div/internal/viewpool/optimization/PerformanceDependentSession$Lightweight;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public abstract class PerformanceDependentSession {

    /* JADX INFO: renamed from: a */
    private static final Companion f135801a = new Companion(null);

    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/yandex/div/internal/viewpool/optimization/PerformanceDependentSession$Companion;", "", "<init>", "()V", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @SourceDebugExtension
    private static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0019J\u001f\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0010¢\u0006\u0004\b\u0010\u0010\u0011R&\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0014R \u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00160\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0007¨\u0006\u001a"}, m150671d2 = {"Lcom/yandex/div/internal/viewpool/optimization/PerformanceDependentSession$Detailed;", "Lcom/yandex/div/internal/viewpool/optimization/PerformanceDependentSession;", "", "", "", "Lcom/yandex/div/internal/viewpool/optimization/PerformanceDependentSession$Detailed$ViewObtainment;", "c", "()Ljava/util/Map;", "viewType", "", "obtainmentDuration", "", "availableViews", "", "isObtainedWithBlock", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;JIZ)V", "Landroidx/collection/ArrayMap;", "", "Landroidx/collection/ArrayMap;", "viewObtainments", "Lcom/yandex/div/internal/viewpool/optimization/PerformanceDependentSession$ViewObtainmentStatistics;", "a", "viewObtainmentStatistics", "ViewObtainment", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @SourceDebugExtension
    public static final class Detailed extends PerformanceDependentSession {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final ArrayMap viewObtainments;

        /* JADX INFO: loaded from: classes12.dex */
        @Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002*)B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB;\b\u0017\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\t\u0010\u000eJ(\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012HÇ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\"R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010%\u001a\u0004\b\u001f\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b#\u0010(¨\u0006+"}, m150671d2 = {"Lcom/yandex/div/internal/viewpool/optimization/PerformanceDependentSession$Detailed$ViewObtainment;", "", "", "obtainmentTime", "obtainmentDuration", "", "availableViews", "", "isObtainedWithBlock", "<init>", "(JJIZ)V", "seen1", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(IJJIZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "c", "(Lcom/yandex/div/internal/viewpool/optimization/PerformanceDependentSession$Detailed$ViewObtainment;Lkotlinx/serialization/encoding/CompositeEncoder;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getObtainmentTime", "()J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getObtainmentDuration", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "()Z", "Companion", "$serializer", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        @Serializable
        public static final /* data */ class ViewObtainment {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            @NotNull
            public static final Companion INSTANCE = new Companion(null);

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            private final long obtainmentTime;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            private final long obtainmentDuration;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
            private final int availableViews;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
            private final boolean isObtainedWithBlock;

            /* JADX INFO: loaded from: classes7.dex */
            @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¨\u0006\u0006"}, m150671d2 = {"Lcom/yandex/div/internal/viewpool/optimization/PerformanceDependentSession$Detailed$ViewObtainment$Companion;", "", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/yandex/div/internal/viewpool/optimization/PerformanceDependentSession$Detailed$ViewObtainment;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
            public static final class Companion {
                private Companion() {
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @NotNull
                public final KSerializer<ViewObtainment> serializer() {
                    return PerformanceDependentSession$Detailed$ViewObtainment$$serializer.f135807a;
                }
            }

            public /* synthetic */ ViewObtainment(int i3, long j3, long j4, int i4, boolean z2, SerializationConstructorMarker serializationConstructorMarker) {
                if (15 != (i3 & 15)) {
                    PluginExceptionsKt.m160228a(i3, 15, PerformanceDependentSession$Detailed$ViewObtainment$$serializer.f135807a.getDescriptor());
                }
                this.obtainmentTime = j3;
                this.obtainmentDuration = j4;
                this.availableViews = i4;
                this.isObtainedWithBlock = z2;
            }

            public ViewObtainment(long j3, long j4, int i3, boolean z2) {
                this.obtainmentTime = j3;
                this.obtainmentDuration = j4;
                this.availableViews = i3;
                this.isObtainedWithBlock = z2;
            }

            /* JADX INFO: renamed from: c */
            public static final /* synthetic */ void m123655c(ViewObtainment self, CompositeEncoder output, SerialDescriptor serialDesc) {
                output.mo160005u(serialDesc, 0, self.obtainmentTime);
                output.mo160005u(serialDesc, 1, self.obtainmentDuration);
                output.mo159999n(serialDesc, 2, self.availableViews);
                output.mo160000o(serialDesc, 3, self.isObtainedWithBlock);
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final int getAvailableViews() {
                return this.availableViews;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final boolean getIsObtainedWithBlock() {
                return this.isObtainedWithBlock;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ViewObtainment)) {
                    return false;
                }
                ViewObtainment viewObtainment = (ViewObtainment) other;
                return this.obtainmentTime == viewObtainment.obtainmentTime && this.obtainmentDuration == viewObtainment.obtainmentDuration && this.availableViews == viewObtainment.availableViews && this.isObtainedWithBlock == viewObtainment.isObtainedWithBlock;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v7, types: [int] */
            /* JADX WARN: Type inference failed for: r1v4, types: [int] */
            /* JADX WARN: Type inference failed for: r1v5 */
            /* JADX WARN: Type inference failed for: r1v6 */
            public int hashCode() {
                int iM42684a = ((((AbstractC3742q.m42684a(this.obtainmentTime) * 31) + AbstractC3742q.m42684a(this.obtainmentDuration)) * 31) + this.availableViews) * 31;
                boolean z2 = this.isObtainedWithBlock;
                ?? r2 = z2;
                if (z2) {
                    r2 = 1;
                }
                return iM42684a + r2;
            }

            public String toString() {
                return "ViewObtainment(obtainmentTime=" + this.obtainmentTime + ", obtainmentDuration=" + this.obtainmentDuration + ", availableViews=" + this.availableViews + ", isObtainedWithBlock=" + this.isObtainedWithBlock + ')';
            }
        }

        @Override // com.yandex.div.internal.viewpool.optimization.PerformanceDependentSession
        /* JADX INFO: renamed from: a */
        public Map mo123652a() {
            ArrayMap arrayMap = this.viewObtainments;
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.m151195f(arrayMap.size()));
            for (Map.Entry entry : arrayMap.entrySet()) {
                Object key = entry.getKey();
                List<ViewObtainment> value = (List) entry.getValue();
                MutableViewObtainmentStatistics mutableViewObtainmentStatistics = new MutableViewObtainmentStatistics();
                Intrinsics.m151743i(value, "value");
                for (ViewObtainment viewObtainment : value) {
                    mutableViewObtainmentStatistics.m123649c(viewObtainment.getAvailableViews(), viewObtainment.getIsObtainedWithBlock());
                }
                linkedHashMap.put(key, mutableViewObtainmentStatistics);
            }
            return linkedHashMap;
        }

        @Override // com.yandex.div.internal.viewpool.optimization.PerformanceDependentSession
        /* JADX INFO: renamed from: b */
        public void mo123653b(String viewType, long obtainmentDuration, int availableViews, boolean isObtainedWithBlock) {
            Intrinsics.m151744j(viewType, "viewType");
            List list = (List) this.viewObtainments.get(viewType);
            if (list == null) {
                return;
            }
            ViewObtainment viewObtainment = new ViewObtainment(System.currentTimeMillis(), obtainmentDuration, availableViews, isObtainedWithBlock);
            synchronized (list) {
                list.add(viewObtainment);
            }
        }

        /* JADX INFO: renamed from: c */
        public final Map m123654c() {
            ArrayMap arrayMap = this.viewObtainments;
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.m151195f(arrayMap.size()));
            for (Map.Entry entry : arrayMap.entrySet()) {
                Object key = entry.getKey();
                List value = (List) entry.getValue();
                Intrinsics.m151743i(value, "value");
                linkedHashMap.put(key, CollectionsKt.m151137o1(value));
            }
            return linkedHashMap;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0010¢\u0006\u0004\b\u000b\u0010\fR \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000fR \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00120\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m150671d2 = {"Lcom/yandex/div/internal/viewpool/optimization/PerformanceDependentSession$Lightweight;", "Lcom/yandex/div/internal/viewpool/optimization/PerformanceDependentSession;", "", "viewType", "", "obtainmentDuration", "", "availableViews", "", "isObtainedWithBlock", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;JIZ)V", "Landroidx/collection/ArrayMap;", "Lcom/yandex/div/internal/viewpool/optimization/MutableViewObtainmentStatistics;", "Landroidx/collection/ArrayMap;", "mutableViewObtainmentStatistics", "", "Lcom/yandex/div/internal/viewpool/optimization/PerformanceDependentSession$ViewObtainmentStatistics;", "a", "()Ljava/util/Map;", "viewObtainmentStatistics", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @SourceDebugExtension
    public static final class Lightweight extends PerformanceDependentSession {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final ArrayMap mutableViewObtainmentStatistics;

        @Override // com.yandex.div.internal.viewpool.optimization.PerformanceDependentSession
        /* JADX INFO: renamed from: a */
        public Map mo123652a() {
            return this.mutableViewObtainmentStatistics;
        }

        @Override // com.yandex.div.internal.viewpool.optimization.PerformanceDependentSession
        /* JADX INFO: renamed from: b */
        public void mo123653b(String viewType, long obtainmentDuration, int availableViews, boolean isObtainedWithBlock) {
            Intrinsics.m151744j(viewType, "viewType");
            MutableViewObtainmentStatistics mutableViewObtainmentStatistics = (MutableViewObtainmentStatistics) this.mutableViewObtainmentStatistics.get(viewType);
            if (mutableViewObtainmentStatistics != null) {
                mutableViewObtainmentStatistics.m123649c(availableViews, isObtainedWithBlock);
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0016\u0010\r\u001a\u0004\u0018\u00010\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\u0082\u0001\u0001\u000e¨\u0006\u000f"}, m150671d2 = {"Lcom/yandex/div/internal/viewpool/optimization/PerformanceDependentSession$ViewObtainmentStatistics;", "", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "a", "()I", "maxSuccessiveBlocked", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/Integer;", "minUnused", "Lcom/yandex/div/internal/viewpool/optimization/MutableViewObtainmentStatistics;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static abstract class ViewObtainmentStatistics {
        private ViewObtainmentStatistics() {
        }

        public /* synthetic */ ViewObtainmentStatistics(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public abstract int mo123647a();

        /* JADX INFO: renamed from: b */
        public abstract Integer mo123648b();

        public String toString() {
            return "ViewObtainmentStatistics(maxSuccessiveBlocked=" + mo123647a() + ", minUnused=" + mo123648b() + ')';
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract Map mo123652a();

    /* JADX INFO: renamed from: b */
    public abstract void mo123653b(String viewType, long obtainmentDuration, int availableViews, boolean isObtainedWithBlock);
}
